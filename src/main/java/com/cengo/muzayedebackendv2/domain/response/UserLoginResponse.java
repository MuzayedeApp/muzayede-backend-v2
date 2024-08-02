package com.cengo.muzayedebackendv2.domain.response;

import lombok.Builder;

@Builder
public record UserLoginResponse(
        String name,
        String surname
) {
}
