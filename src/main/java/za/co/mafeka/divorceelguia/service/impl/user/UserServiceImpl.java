package za.co.mafeka.divorceelguia.service.impl.user;

import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import za.co.mafeka.divorceelguia.dto.ApiResponse;
import za.co.mafeka.divorceelguia.dto.user.UserRequest;
import za.co.mafeka.divorceelguia.dto.user.UserResponse;
import za.co.mafeka.divorceelguia.mapper.UserMapper;
import za.co.mafeka.divorceelguia.model.Role;
import za.co.mafeka.divorceelguia.model.User;
import za.co.mafeka.divorceelguia.model.enums.LanguageType;
import za.co.mafeka.divorceelguia.model.enums.RoleType;
import za.co.mafeka.divorceelguia.repository.RoleRepository;
import za.co.mafeka.divorceelguia.repository.UserRepository;
import za.co.mafeka.divorceelguia.service.UserService;

import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserServiceImpl implements UserService {

    private final UserRepository repository;
    private final RoleRepository roleRepository;
    private final UserMapper mapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public ApiResponse<UserResponse> create(UserRequest request) {
        String email = request.user().emailAddress().trim().toLowerCase();
        log.info("Creating user with email: {}", email);

        if (repository.existsByEmailAddress(email)) {
            throw new EntityExistsException("User with email '" + email + "' already exists");
        }

        User saved = repository.save(toEntity(request));
        return ApiResponse.success("User created successfully", toResponse(saved));
    }

    @Override
    public ApiResponse<UserResponse> getById(UUID id) {
        User user = findOrThrow(id);
        return ApiResponse.success("User retrieved successfully", toResponse(user));
    }

    @Override
    public ApiResponse<UserResponse> getAllOrdered() {
        List<User> users = repository.findAll(Sort.by(Sort.Direction.DESC, "firstName"));
        return ApiResponse.success("All users retrieved successfully", toListResponse(users));
    }

    @Override
    @Transactional
    public ApiResponse<UserResponse> update(UUID id, UserRequest request) {
        User existing = findOrThrow(id);
        var dto = request.user();

        String newEmail = dto.emailAddress().trim().toLowerCase();
        if (!existing.getEmailAddress().equalsIgnoreCase(newEmail)
                && repository.existsByEmailAddress(newEmail)) {
            throw new EntityExistsException("User with email '" + newEmail + "' already exists");
        }

        existing.setFirstName(dto.firstName().trim());
        existing.setLastName(dto.lastName().trim());
        existing.setMobileNumber(dto.mobileNumber().trim());
        existing.setEmailAddress(newEmail);

        // FIX: getUsername() returns email, so don't overwrite username with email
        // Only update username field if client sent it
        if (dto.username() != null && !dto.username().isBlank()) {
            existing.setUsername(dto.username().trim());
        }

        if (dto.password() != null && !dto.password().isBlank()) {
            existing.setPassword(passwordEncoder.encode(dto.password().trim()));
        }

        if (dto.idNumber() != null) {
            existing.setIdNumber(dto.idNumber().trim());
        }

        existing.setPreferredLanguageType(LanguageType.getByType(dto.preferredLanguage()));
        existing.setProvince(dto.province());
        existing.setTown(dto.town());

        // FIX: was dto.role() -> now dto.roles() Set<String>
        if (dto.roles() != null && !dto.roles().isEmpty()) {
            existing.setRoles(resolveRoles(dto.roles()));
        }

        User updated = repository.save(existing);
        return ApiResponse.success("User updated successfully", toResponse(updated));
    }

    @Override
    @Transactional
    public ApiResponse<Object> delete(UUID id) {
        User user = findOrThrow(id);
        repository.delete(user);
        log.warn("Deleted user: {} - {}", user.getId(), user.getEmailAddress());
        return ApiResponse.success("User deleted successfully", null);
    }

    // --- Helpers ---

    private User findOrThrow(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found: " + id));
    }

    private User toEntity(UserRequest request) {
        var dto = request.user();

        // FIX: use mapper for field mapping, then set password + roles manually
        // Mapper ignores password + roles on purpose (see UserMapper)
        User user = mapper.toEntity(dto);

        user.setUsername(dto.username() != null && !dto.username().isBlank()
                ? dto.username().trim()
                : dto.emailAddress().trim().toLowerCase());
        user.setEmailAddress(dto.emailAddress().trim().toLowerCase());

        // Password is REQUIRED on create
        if (dto.password() == null || dto.password().isBlank()) {
            throw new IllegalArgumentException("Password is required");
        }

        user.setIdNumber(passwordEncoder.encode(dto.idNumber().trim()));
        user.setPassword(passwordEncoder.encode(dto.password().trim()));

        // FIX: was dto.role() -> now dto.roles()
        user.setRoles(resolveRoles(
                dto.roles() != null && !dto.roles().isEmpty()
                        ? dto.roles()
                        : Set.of("User")
        ));

        return user;
    }

    private Set<Role> resolveRoles(Set<String> roleStrings) {
        Set<RoleType> roleTypes = RoleType.getByTypes(roleStrings);
        return roleTypes.stream()
                .map(roleType -> roleRepository.findByName(roleType)
                        .orElseThrow(() -> new EntityNotFoundException("Role not found: " + roleType)))
                .collect(Collectors.toSet());
    }

    private UserResponse toResponse(User user) {
        return UserResponse.builder()
                .users(List.of(mapper.toDto(user)))
                .build();
    }

    private UserResponse toListResponse(List<User> users) {
        return UserResponse.builder()
                .users(mapper.toDtoList(users))
                .build();
    }
}