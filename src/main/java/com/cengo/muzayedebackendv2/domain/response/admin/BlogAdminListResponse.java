package com.cengo.muzayedebackendv2.domain.response.admin;


import java.util.UUID;

public record BlogAdminListResponse(
        UUID id,
        String name,
        String pageTitle
) {
}
