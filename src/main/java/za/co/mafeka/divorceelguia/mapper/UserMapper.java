package za.co.mafeka.divorceelguia.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;
import za.co.mafeka.divorceelguia.dto.user.UserDto;
import za.co.mafeka.divorceelguia.dto.user.UserRequest;
import za.co.mafeka.divorceelguia.model.Role;
import za.co.mafeka.divorceelguia.model.User;
import za.co.mafeka.divorceelguia.model.enums.LanguageType;
import za.co.mafeka.divorceelguia.model.enums.RoleType;

import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UserMapper {

    @Mapping(target = "password", ignore = true)
    @Mapping(target = "preferredLanguage", source = "preferredLanguageType")
    @Mapping(target = "roles", source = "roles", qualifiedByName = "rolesToStrings")
    UserDto toDto(User user);

    List<UserDto> toDtoList(List<User> users);

    @Mapping(target = "roles", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "preferredLanguageType", source = "user.preferredLanguage")
    User toEntity(UserRequest req);

    @Mapping(target = "roles", source = "roles", qualifiedByName = "stringsToRoles")
    @Mapping(target = "password", ignore = true)
    User toEntity(UserDto dto);

    @Named("rolesToStrings")
    default Set<String> rolesToStrings(Set<Role> roles) {
        if (roles == null) return Set.of();
        return roles.stream()
                .filter(r -> r != null && r.getName() != null)
                .map(r -> r.getName().name())
                .collect(Collectors.toSet());
    }

    @Named("stringsToRoles")
    default Set<Role> stringsToRoles(Set<String> roles) {
        if (roles == null) return Set.of();
        return roles.stream()
                .filter(Objects::nonNull)
                .map(name -> new Role(RoleType.getByType(name)))
                .collect(Collectors.toSet());
    }

    default String mapLanguageType(LanguageType languageType) {
        if (languageType == null) return null;
        return languageType.name();
    }

    default LanguageType mapLanguage(String language) {
        if (language == null || language.isBlank()) return LanguageType.ENGLISH;
        return LanguageType.getByType(language);
    }
}