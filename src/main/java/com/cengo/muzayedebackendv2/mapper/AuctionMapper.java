package com.cengo.muzayedebackendv2.mapper;

import com.cengo.muzayedebackendv2.domain.entity.Auction;
import com.cengo.muzayedebackendv2.domain.request.AuctionSaveRequest;
import com.cengo.muzayedebackendv2.domain.request.AuctionUpdateRequest;
import com.cengo.muzayedebackendv2.domain.response.AssetResponse;
import com.cengo.muzayedebackendv2.domain.response.AuctionDetailResponse;
import com.cengo.muzayedebackendv2.domain.response.AuctionDraftResponse;
import com.cengo.muzayedebackendv2.domain.response.AuctionResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = "spring")
public interface AuctionMapper {

    Auction convertToAuction(AuctionSaveRequest request);

    @Mapping(target = "id", source = "auction.id")
    AuctionResponse convertToAuctionResponse(Auction auction, AssetResponse coverAsset);

    @Mapping(target = "id", source = "auction.id")
    AuctionDetailResponse convertToAuctionDetailResponse(Auction auction, AssetResponse coverAsset);

    AuctionDraftResponse convertToAuctionDraftResponse(Auction auction);

    void updateAuction(@MappingTarget Auction auction, AuctionUpdateRequest auctionUpdateRequest);

}
