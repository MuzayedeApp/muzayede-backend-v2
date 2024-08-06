package com.cengo.muzayedebackendv2.service;

import com.cengo.muzayedebackendv2.domain.dto.CreateAssetDTO;
import com.cengo.muzayedebackendv2.domain.entity.Auction;
import com.cengo.muzayedebackendv2.domain.entity.enums.AssetDomainType;
import com.cengo.muzayedebackendv2.domain.request.AuctionSaveRequest;
import com.cengo.muzayedebackendv2.domain.request.AuctionUpdateRequest;
import com.cengo.muzayedebackendv2.domain.response.AssetResponse;
import com.cengo.muzayedebackendv2.domain.response.AuctionResponse;
import com.cengo.muzayedebackendv2.mapper.AuctionMapper;
import com.cengo.muzayedebackendv2.repository.AuctionRepository;
import com.cengo.muzayedebackendv2.service.base.BaseEntityService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

@Service
public class AuctionService extends BaseEntityService<Auction, AuctionRepository> {
    private final AssetService assetService;
    private final AuctionMapper auctionMapper;


    protected AuctionService(AuctionRepository repository, AssetService assetService, AuctionMapper auctionMapper) {
        super(repository);
        this.assetService = assetService;
        this.auctionMapper = auctionMapper;
    }

    @Transactional
    public AuctionResponse saveAuction(AuctionSaveRequest auctionSaveRequest, MultipartFile coverImage) {
        Auction auction = save(auctionMapper.convertToAuction(auctionSaveRequest));

        CreateAssetDTO dto = CreateAssetDTO.builder()
                .referenceId(auction.getId())
                .domainType(AssetDomainType.AUCTION_COVER_IMAGE)
                .file(coverImage)
                .build();
        AssetResponse asset = assetService.createAsset(dto);

        return auctionMapper.convertToAuctionResponse(auction, asset);
    }

    public AuctionResponse updateAuction(UUID auctionId, AuctionUpdateRequest auctionUpdateRequest) {
        Auction auction = getById(auctionId);
        auctionMapper.updateAuction(auction, auctionUpdateRequest);
        AssetResponse coverAsset = assetService.getAssetByReferenceId(auctionId);

        return auctionMapper.convertToAuctionResponse(save(auction), coverAsset);
    }
}
