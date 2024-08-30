package com.cengo.muzayedebackendv2.mapper;

import com.cengo.muzayedebackendv2.domain.entity.Auction;
import com.cengo.muzayedebackendv2.domain.request.AuctionSaveRequest;
import com.cengo.muzayedebackendv2.domain.request.AuctionUpdateRequest;
import com.cengo.muzayedebackendv2.domain.response.AssetResponse;
import com.cengo.muzayedebackendv2.domain.response.admin.AuctionAdminListResponse;
import com.cengo.muzayedebackendv2.domain.response.admin.AuctionAdminResponse;
import com.cengo.muzayedebackendv2.domain.response.auction.AuctionListResponse;
import com.cengo.muzayedebackendv2.domain.response.auction.AuctionResponse;
import com.cengo.muzayedebackendv2.domain.response.auction.PastAuctionListResponse;
import com.cengo.muzayedebackendv2.domain.response.lot.LotAuctionResponse;
import org.mapstruct.*;
import org.springframework.data.domain.Page;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;


@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = "spring")
public interface AuctionMapper {

    Auction convertToAuction(AuctionSaveRequest request);

    @Mapping(target = "id", source = "auction.id")
    AuctionListResponse convertToAuctionListResponse(Auction auction, AssetResponse coverImage, Integer remainingTimeInMinutes, String infoText);

    @Mapping(target = "id", source = "auction.id")
    PastAuctionListResponse convertToPastAuctionListResponse(Auction auction, AssetResponse coverImage);

    @Mapping(target = "id", source = "auction.id")
    AuctionAdminResponse convertToAuctionAdminResponse(Auction auction, AssetResponse coverAsset);

    AuctionAdminListResponse convertToAuctionListResponse(Auction auction);

    AuctionResponse convertToAuctionListResponse(Page<LotAuctionResponse> lots);

    void updateAuction(@MappingTarget Auction auction, AuctionUpdateRequest auctionUpdateRequest);



}
