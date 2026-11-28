package za.co.mafeka.divorceelguia.controller;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.*;
import za.co.mafeka.divorceelguia.dto.jwt.AuthRequest;
import za.co.mafeka.divorceelguia.security.TokenService;

@AllArgsConstructor
@RestController
@RequestMapping("/api/v1/legal-services/authenticate")
public class AuthController {
    private final AuthenticationManager authManager;
    private final TokenService tokenService;

    @PostMapping
    public ResponseEntity<String> authenticate(@RequestBody AuthRequest request) {
        Authentication authentication = null;
        try {
            authentication = authManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.userName(), request.password())
            );

            return ResponseEntity.status(HttpStatus.OK).body(tokenService.generateToken(authentication));
        } catch (AuthenticationException e) {
            throw new RuntimeException(e);
        }
    }
}
