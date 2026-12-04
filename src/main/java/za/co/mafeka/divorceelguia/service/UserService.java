package za.co.mafeka.divorceelguia.service;

import za.co.mafeka.divorceelguia.dto.ApiResponse;
import za.co.mafeka.divorceelguia.dto.user.UserRequest;
import za.co.mafeka.divorceelguia.dto.user.UserResponse;

import java.util.UUID;

public interface UserService {
    ApiResponse<UserResponse> create(UserRequest request);
    ApiResponse<UserResponse> update(UUID id, UserRequest request);
    ApiResponse<UserResponse> getById(UUID id);
    ApiResponse<UserResponse> getAllOrdered();
    ApiResponse<Object> delete(UUID id);
}