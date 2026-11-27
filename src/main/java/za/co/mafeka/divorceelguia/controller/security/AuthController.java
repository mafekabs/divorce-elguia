package za.co.mafeka.divorceelguia.controller;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.*;
import za.co.mafeka.divorceelguia.dto.jwt.AuthRequest;
import za.co.mafeka.divorceelguia.security.JWTUtil;

@AllArgsConstructor
@RestController
@RequestMapping("/api/v1/legal-services/authenticate")
public class AuthController {
    private final AuthenticationManager authManager;
    private final JWTUtil jwtUtil;

    @PostMapping
    public ResponseEntity<String> authenticate(@RequestBody AuthRequest request) {
        try {
            authManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.userName(), request.password())
            );

            return ResponseEntity.status(HttpStatus.OK).body(jwtUtil.generateToken(request.userName()));
        } catch (AuthenticationException e) {
            throw new RuntimeException(e);
        }
    }
}
