package com.cengo.muzayedebackendv2.service;

import com.cengo.muzayedebackendv2.domain.dto.SaveAssetDTO;
import com.cengo.muzayedebackendv2.domain.entity.Auction;
import com.cengo.muzayedebackendv2.domain.entity.enums.AssetDomainType;
import com.cengo.muzayedebackendv2.domain.entity.enums.AuctionState;
import com.cengo.muzayedebackendv2.domain.request.AuctionSaveRequest;
import com.cengo.muzayedebackendv2.domain.request.AuctionUpdateRequest;
import com.cengo.muzayedebackendv2.domain.response.AssetResponse;
import com.cengo.muzayedebackendv2.domain.response.AuctionDetailResponse;
import com.cengo.muzayedebackendv2.domain.response.AuctionDraftResponse;
import com.cengo.muzayedebackendv2.domain.response.AuctionResponse;
import com.cengo.muzayedebackendv2.exception.ItemNotFoundException;
import com.cengo.muzayedebackendv2.exception.message.ErrorMessage;
import com.cengo.muzayedebackendv2.mapper.AuctionMapper;
import com.cengo.muzayedebackendv2.repository.AuctionRepository;
import com.cengo.muzayedebackendv2.service.base.BaseEntityService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;

@Service
public class AuctionService extends BaseEntityService<Auction, AuctionRepository> {
    private final AssetService assetService;
    private final AuctionMapper auctionMapper;
    private final LotService lotService;


    protected AuctionService(AuctionRepository repository, AssetService assetService, AuctionMapper auctionMapper, LotService lotService) {
        super(repository);
        this.assetService = assetService;
        this.auctionMapper = auctionMapper;
        this.lotService = lotService;
    }

    @Transactional
    public AuctionResponse saveAuction(AuctionSaveRequest auctionSaveRequest, MultipartFile coverImage) {
        Auction auction = save(auctionMapper.convertToAuction(auctionSaveRequest));

        SaveAssetDTO dto = SaveAssetDTO.builder()
                .referenceId(auction.getId())
                .domainType(AssetDomainType.AUCTION_COVER_IMAGE)
                .file(coverImage)
                .build();
        AssetResponse asset = assetService.saveAsset(dto);

        return auctionMapper.convertToAuctionResponse(auction, asset);
    }

    @Transactional
    public AuctionResponse updateAuction(UUID auctionId, AuctionUpdateRequest auctionUpdateRequest) {
        Auction auction = getById(auctionId);
        auctionMapper.updateAuction(auction, auctionUpdateRequest);

        return getAuctionResponse(save(auction));
    }

    @Transactional
    public void deleteAuction(UUID auctionId) {
        lotService.deleteAllByAuctionId(auctionId);
        assetService.deleteAllByReferenceId(auctionId);
        delete(auctionId);
    }

    @Transactional
    public AuctionResponse setReady(UUID auctionId) {
        Auction auction = getById(auctionId);
        auction.setState(AuctionState.READY);

        lotService.setLotsReady(auctionId, auction.getEndTime());
        return getAuctionResponse(save(auction));
    }

    @Transactional
    public AuctionResponse setDraft(UUID auctionId) {
        Auction auction = getById(auctionId);
        auction.setState(AuctionState.DRAFT);

        lotService.setLotsDraft(auctionId);
        return getAuctionResponse(save(auction));
    }

    public AuctionResponse getAuctionById(UUID auctionId) {
        Auction auction = getById(auctionId);
        return getAuctionResponse(auction);
    }

    public AuctionDetailResponse getCurrentAuction() {
        Auction auction = getRepository().findByState(AuctionState.READY)
                .orElseThrow(() -> new ItemNotFoundException(ErrorMessage.CURRENT_AUCTION_NOT_FOUND));
        return getAuctionDetailResponse(auction);
    }

    public Page<AuctionDetailResponse> getPastAuctions(Pageable pageable) {
        Page<Auction> pastAuctions = getRepository().findAllByStateOrderByEndTimeDesc(AuctionState.COMPLETED, pageable);

        return pastAuctions.map(this::getAuctionDetailResponse);
    }

    public List<AuctionDraftResponse> getDraftAuctions() {
        List<Auction> draftAuctions = getRepository().findAllByStateOrderByName(AuctionState.DRAFT);

        return draftAuctions.stream().map(auctionMapper::convertToAuctionDraftResponse).toList();
    }


    private AuctionResponse getAuctionResponse(Auction auction) {
        var coverAsset = assetService.getAssetByReferenceIdAndType(auction.getId(), AssetDomainType.AUCTION_COVER_IMAGE);
        return auctionMapper.convertToAuctionResponse(auction, coverAsset);
    }

    private AuctionDetailResponse getAuctionDetailResponse(Auction auction) {
        var coverAsset = assetService.getAssetByReferenceIdAndType(auction.getId(), AssetDomainType.AUCTION_COVER_IMAGE);
        return auctionMapper.convertToAuctionDetailResponse(auction, coverAsset);
    }
}
