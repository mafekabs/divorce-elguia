package za.co.mafeka.divorceelguia.service.impl.security;

import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Service;
import za.co.mafeka.divorceelguia.dto.ApiResponse;
import za.co.mafeka.divorceelguia.dto.jwt.AuthRequest;
import za.co.mafeka.divorceelguia.dto.service.LegalServiceResponse;
import za.co.mafeka.divorceelguia.security.TokenService;
import za.co.mafeka.divorceelguia.service.AuthenticationService;

import java.util.List;

@AllArgsConstructor
@Service
public class AuthenticationServiceImpl implements AuthenticationService {
    private final AuthenticationManager authManager;
    private final TokenService tokenService;

    public ApiResponse<?> authenticate(AuthRequest request) {
        Authentication authentication = null;
        try {
            authentication = authManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.userName(), request.password())
            );

            return ApiResponse.success(tokenService.generateToken(authentication));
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