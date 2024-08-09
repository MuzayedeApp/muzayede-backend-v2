package com.cengo.muzayedebackendv2.mapper;

import com.cengo.muzayedebackendv2.domain.dto.LotAuctionResponseDTO;
import com.cengo.muzayedebackendv2.domain.dto.LotResponseDTO;
import com.cengo.muzayedebackendv2.domain.entity.Lot;
import com.cengo.muzayedebackendv2.domain.request.LotSaveRequest;
import com.cengo.muzayedebackendv2.domain.request.LotUpdateRequest;
import com.cengo.muzayedebackendv2.domain.response.AssetResponse;
import com.cengo.muzayedebackendv2.domain.response.admin.LotAdminResponse;
import com.cengo.muzayedebackendv2.domain.response.lot.LotAuctionResponse;
import com.cengo.muzayedebackendv2.domain.response.lot.LotResponse;
import org.mapstruct.*;

import java.util.List;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = "spring")
public interface LotMapper {

    Lot convertToLot(LotSaveRequest request);

    @Mapping(target = "id", source = "lot.id")
    LotAdminResponse convertToLotAdminResponse(Lot lot, AssetResponse coverImage,
                                                List<AssetResponse> mediaAssets, String artistName);

    LotResponse convertToLotResponse(Lot lot, LotResponseDTO dto);

    LotAuctionResponse convertToLotAuctionResponse(Lot lot, LotAuctionResponseDTO dto);

    void updateLot(@MappingTarget Lot lot, LotUpdateRequest lotUpdateRequest);

}
