package za.co.mafeka.divorceelguia.model.enums;

import lombok.Getter;
import za.co.mafeka.divorceelguia.model.Role;

import java.util.HashSet;
import java.util.Set;

import lombok.Getter;
import java.util.HashSet;
import java.util.Set;

@Getter
public enum RoleType {
    ROLE_USER("User"),
    ROLE_ADMIN("Admin"),
    ROLE_MANAGER("Manager"),
    ROLE_CUSTOMER("Customer"),
    ROLE_SELLER("Seller");

    private final String role;

    RoleType(String role) {
        this.role = role;
    }

    public static RoleType getByType(String typeValue) {
        if (typeValue == null || typeValue.isBlank()) {
            throw new IllegalArgumentException("Role type cannot be null or empty");
        }

        String normalized = typeValue.trim();

        for (RoleType type : values()) {
            if (type.getRole().equalsIgnoreCase(normalized)
                    || type.name().equalsIgnoreCase(normalized)) {
                return type;
            }
        }

        throw new IllegalArgumentException("Unknown RoleType: " + typeValue);
    }

    public static Set<RoleType> getByTypes(Set<String> typeValues) {
        if (typeValues == null || typeValues.isEmpty()) {
            return Set.of(ROLE_USER);
        }

        Set<RoleType> result = new HashSet<>();
        for (String value : typeValues) {
            result.add(getByType(value));
        }
        return result;
    }
}