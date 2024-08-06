package com.cengo.muzayedebackendv2.domain.dto;

import com.cengo.muzayedebackendv2.domain.entity.enums.AssetDomainType;
import com.cengo.muzayedebackendv2.domain.validation.CompatibleType;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

@Builder
@CompatibleType
public record CreateAssetDTO(
        @NotNull UUID referenceId,
        @NotNull MultipartFile file,
        @NotNull AssetDomainType domainType,
        Integer orderNo
) {
}
