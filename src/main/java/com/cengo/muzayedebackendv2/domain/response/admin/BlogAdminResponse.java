package com.cengo.muzayedebackendv2.domain.response.admin;

import java.util.UUID;

public record BlogAdminResponse(
        UUID blogId,
        String content,
        String name,
        String keywords,
        String metaDescription,
        String pageTitle
) {
}
