package za.co.mafeka.divorceelguia.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import za.co.mafeka.divorceelguia.dto.ApiResponse;
import za.co.mafeka.divorceelguia.dto.jwt.AuthRequest;
import za.co.mafeka.divorceelguia.dto.service.LegalServiceDto;
import za.co.mafeka.divorceelguia.dto.service.LegalServiceResponse;
import za.co.mafeka.divorceelguia.model.LegalService;
import za.co.mafeka.divorceelguia.security.JWTUtil;

import java.util.List;

@AllArgsConstructor
@Service
public class AuthenticationService {
    private final AuthenticationManager authManager;
    private final JWTUtil jwtUtil;

    public ApiResponse<?> authenticate(AuthRequest request) {
        try {
            authManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.userName(), request.password())
            );

            return ApiResponse.success(jwtUtil.generateToken(request.userName()));
        } catch (AuthenticationException e) {
            throw new RuntimeException(e);
        }
    }

    private LegalServiceResponse toResponse() {
        return LegalServiceResponse.builder()
                .legalServices(List.of())
                .build();
    }
}
