package com.cengo.muzayedebackendv2.domain.response;

import lombok.Builder;

@Builder
public record LoginResponse (
        String token,
        UserLoginResponse user,
        Boolean admin
) {
}
