package com.cengo.muzayedebackendv2.mapper;

import com.cengo.muzayedebackendv2.domain.LotUserWatchlistResponse;
import com.cengo.muzayedebackendv2.domain.response.lot.LotAuctionResponse;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = "spring")
public interface UserWatchlistLotResponseMapper {

    LotUserWatchlistResponse convertToLotUserWatchlistResponse(LotAuctionResponse source);
}
