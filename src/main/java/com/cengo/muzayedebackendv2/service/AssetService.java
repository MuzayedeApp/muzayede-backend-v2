package com.cengo.muzayedebackendv2.service;

import com.cengo.muzayedebackendv2.config.properties.AppProperties;
import com.cengo.muzayedebackendv2.domain.dto.SaveAssetDTO;
import com.cengo.muzayedebackendv2.domain.entity.Asset;
import com.cengo.muzayedebackendv2.domain.entity.enums.AssetDomainType;
import com.cengo.muzayedebackendv2.domain.response.AssetResponse;
import com.cengo.muzayedebackendv2.mapper.AssetMapper;
import com.cengo.muzayedebackendv2.repository.AssetRepository;
import com.cengo.muzayedebackendv2.service.base.BaseEntityService;
import com.cengo.muzayedebackendv2.service.file.FileService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;

@Service
@Validated
public class AssetService extends BaseEntityService<Asset, AssetRepository> {
    private final FileService fileService;
    private final AssetMapper assetMapper;

    private final AppProperties appProperties;

    protected AssetService(AssetRepository repository, FileService fileService, AssetMapper assetMapper, AppProperties appProperties) {
        super(repository);
        this.fileService = fileService;
        this.assetMapper = assetMapper;
        this.appProperties = appProperties;
    }

    @Transactional
    public AssetResponse saveAsset(@Valid SaveAssetDTO saveRequest) {
        Asset asset = save(assetMapper.convertToAsset(saveRequest));
        String url = uploadFile(asset.getId(), saveRequest.file());
        asset.setUrl(url);

        return assetMapper.convertToAssetResponse(asset);
    }

    @Transactional
    public List<AssetResponse> saveAssets(@Valid List<SaveAssetDTO> saveRequests) {
        return saveRequests.stream().map(this::saveAsset).toList();
    }


    public AssetResponse getAssetByReferenceIdAndType(UUID referenceId, AssetDomainType type) {
        if (type == AssetDomainType.AUCTION_COVER_IMAGE) {
            return getAssetByReferenceId(referenceId);
        }
        return assetMapper.convertToAssetResponse(getRepository().findByReferenceIdAndDomainType(referenceId, type));
    }

    public List<AssetResponse> getAssetsByReferenceIdAndType(UUID referenceId, AssetDomainType type) {
        return assetMapper.convertToAssetResponses(getRepository().findAllByReferenceIdAndDomainTypeOrderByOrderNo(referenceId, type));
    }


    private AssetResponse getAssetByReferenceId(UUID referenceId) {
        return assetMapper.convertToAssetResponse(getRepository().findByReferenceId(referenceId));
    }

    private String uploadFile(UUID assetId, MultipartFile file) {
        String fileKey = String.valueOf(assetId);
        fileService.uploadFile(file, fileKey);
        return appProperties.awsBaseUrl() + fileKey;
    }
}
