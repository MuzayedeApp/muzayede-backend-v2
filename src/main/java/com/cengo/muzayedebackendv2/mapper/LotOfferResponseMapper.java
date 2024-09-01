package com.cengo.muzayedebackendv2.mapper;

import com.cengo.muzayedebackendv2.domain.dto.OfferWithBidsDTO;
import com.cengo.muzayedebackendv2.domain.response.lot.LotOfferResponse;
import com.cengo.muzayedebackendv2.mapper.config.DefaultMapperConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = DefaultMapperConfiguration.class)
public interface LotOfferResponseMapper {

    @Mapping(target = "id", source = "offer.id")
    @Mapping(target = "price", source = "offer.price")
    @Mapping(target = "time", source = "offer.time")
    LotOfferResponse convertToLotOfferResponse(OfferWithBidsDTO dto);
}
