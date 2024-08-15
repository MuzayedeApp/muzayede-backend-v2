package com.cengo.muzayedebackendv2.mapper;

import com.cengo.muzayedebackendv2.domain.dto.BidDTO;
import com.cengo.muzayedebackendv2.domain.entity.Bid;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;
import java.util.UUID;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = "spring")
public interface BidMapper {

    BidMapper INSTANCE = Mappers.getMapper(BidMapper.class);

    Bid converToBid(BidDTO dto, UUID lotId);
}

