package za.co.mafeka.divorceelguia.dto.user;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record UserRequest(
        @Valid // FIX: triggers validation inside UserDto
        @NotNull
        @JsonProperty("user")
        UserDto user
) {}
