package com.cengo.muzayedebackendv2.domain.response.admin;

import com.cengo.muzayedebackendv2.domain.response.AssetResponse;

import java.util.UUID;

public record BlogAdminResponse(
        UUID blogId,
        String content,
        String name,
        String keywords,
        String metaDescription,
        String pageTitle,
        AssetResponse coverImage
) {
}
