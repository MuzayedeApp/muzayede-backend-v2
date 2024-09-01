package com.cengo.muzayedebackendv2.domain.response.admin;


public record BlogAdminResponse(
        String content,
        String name,
        String keywords,
        String metaDescription,
        String pageTitle
) {
}
