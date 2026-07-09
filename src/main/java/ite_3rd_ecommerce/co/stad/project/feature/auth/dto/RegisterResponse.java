package ite_3rd_ecommerce.co.stad.project.feature.auth.dto;

import lombok.Builder;

@Builder
public record RegisterResponse(
        String userId,
        String username,
        String email,
        String firstName,
        String lastName,
        String phoneNumber
) {
}