package com.cengo.muzayedebackendv2.mapper;

import com.cengo.muzayedebackendv2.domain.entity.Lot;
import com.cengo.muzayedebackendv2.domain.request.LotSaveRequest;
import com.cengo.muzayedebackendv2.domain.request.LotUpdateRequest;
import com.cengo.muzayedebackendv2.domain.response.AssetResponse;
import com.cengo.muzayedebackendv2.domain.response.LotResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = "spring")
public interface LotMapper {
    Lot convertToLot(LotSaveRequest request);

    @Mapping(target = "id", source = "lot.id")
    LotResponse convertToLotResponse(Lot lot, AssetResponse coverImage,
                                     List<AssetResponse> mediaAssets);

    void updateLot(@MappingTarget Lot lot, LotUpdateRequest lotUpdateRequest);
}
