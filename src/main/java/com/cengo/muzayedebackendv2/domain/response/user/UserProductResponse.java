package com.cengo.muzayedebackendv2.domain.response.user;

public record UserProductResponse(
        String name,
        String surname,
        String email,
        String phone,
        String address
) {
}
