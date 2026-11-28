package za.co.mafeka.divorceelguia.service;

import za.co.mafeka.divorceelguia.dto.ApiResponse;
import za.co.mafeka.divorceelguia.dto.jwt.AuthRequest;

public interface AuthenticationService {
    public ApiResponse<?> authenticate(AuthRequest request);
}
