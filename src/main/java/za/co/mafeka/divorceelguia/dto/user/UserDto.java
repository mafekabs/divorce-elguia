package za.co.mafeka.divorceelguia.dto.user;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record UserDto(
        UUID id,

        @JsonProperty("user-name")
        String username,

        @NotBlank
        @JsonProperty("id-number")
        String idNumber,

        @NotBlank
        @JsonProperty("first-name")
        String firstName,

        @NotBlank
        @JsonProperty("last-name")
        String lastName,

        @NotBlank
        @JsonProperty("mobile-number")
        String mobileNumber,

        @NotBlank
        @Email
        @JsonProperty("email-address")
        String emailAddress,

        // FIX: write-only, never returned in JSON response
        // On UPDATE, allow null/blank = don't change password
        @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
        String password,

        // FIX: Set<String> to match Set<Role> in User
        // Accepts: ["User"], ["Admin", "User"], ["ROLE_ADMIN"]
        @NotEmpty
        @JsonProperty("roles")
        Set<String> roles,

        @NotBlank
        @JsonProperty("preferred-language")
        String preferredLanguage,

        @NotBlank
        String province,

        @NotBlank
        String town,

        @JsonProperty("modified-at")
        LocalDateTime modifiedAt,

        @JsonProperty("created-at")
        LocalDateTime createdAt
) {}