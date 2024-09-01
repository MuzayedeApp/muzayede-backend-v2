package com.cengo.muzayedebackendv2.domain.response.blog;


public record BlogResponse(
        String content,
        String name,
        String keywords,
        String metaDescription,
        String pageTitle
) {
}
