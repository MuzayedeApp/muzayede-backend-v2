package com.cengo.muzayedebackendv2.mapper;

import com.cengo.muzayedebackendv2.domain.entity.Artist;
import com.cengo.muzayedebackendv2.domain.request.ArtistSaveRequest;
import com.cengo.muzayedebackendv2.domain.response.ArtistResponse;
import com.cengo.muzayedebackendv2.domain.response.AssetResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = "spring")
public interface ArtistMapper {

    @Mapping(target = "summary", source = "summary", qualifiedByName = "mapStringToByteArray")
    @Mapping(target = "biography", source = "biography", qualifiedByName = "mapStringToByteArray")
    Artist convertToArtist(ArtistSaveRequest request);

    @Mapping(target = "id", source = "artist.id")
    @Mapping(target = "summary", source = "artist.summary", qualifiedByName = "mapByteArrayToString")
    ArtistResponse convertToArtistResponse(Artist artist, AssetResponse profileImage);


    @Named("mapByteArrayToString")
    default String mapInfo(byte[] source) {
        return new String(source);
    }

    @Named("mapStringToByteArray")
    default byte[] mapInfo(String source) {
        return source.getBytes();
    }
}
