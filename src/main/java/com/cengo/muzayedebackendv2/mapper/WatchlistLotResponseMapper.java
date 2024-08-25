package com.cengo.muzayedebackendv2.mapper;

import com.cengo.muzayedebackendv2.domain.LotWatchlistResponse;
import com.cengo.muzayedebackendv2.domain.response.lot.LotAuctionResponse;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = "spring")
public interface WatchlistLotResponseMapper {

    LotWatchlistResponse convetToLotWatchlistResponse(LotAuctionResponse source);
}
