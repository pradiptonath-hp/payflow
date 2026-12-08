package payflow.user.dto;

import java.time.LocalDateTime;

public record RegisterResponse(
        Long id,
        String firstName,
        String lastName,
        String email,
        LocalDateTime createdAt,
        String message
) {
}