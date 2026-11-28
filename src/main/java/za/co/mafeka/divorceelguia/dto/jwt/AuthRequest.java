package za.co.mafeka.divorceelguia.dto.jwt;

public record AuthRequest(
        String userName,
        String password
) {}
