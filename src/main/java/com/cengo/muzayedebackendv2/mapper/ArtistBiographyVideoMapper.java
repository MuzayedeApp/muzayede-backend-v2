package com.cengo.muzayedebackendv2.mapper;

import com.cengo.muzayedebackendv2.domain.dto.SaveVideoDTO;
import com.cengo.muzayedebackendv2.domain.entity.ArtistBiographyVideo;
import com.cengo.muzayedebackendv2.domain.response.ArtistBiographyVideoResponse;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = "spring")
public interface ArtistBiographyVideoMapper {
    List<ArtistBiographyVideo> convertToVideos(List<SaveVideoDTO> saveRequests);

    List<ArtistBiographyVideoResponse> convertToVideoResponses(List<ArtistBiographyVideo> artistBiographyVideo);
}
