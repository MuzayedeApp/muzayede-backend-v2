package com.cengo.muzayedebackendv2.service;

import com.cengo.muzayedebackendv2.domain.dto.SaveAssetDTO;
import com.cengo.muzayedebackendv2.domain.dto.SaveVideoDTO;
import com.cengo.muzayedebackendv2.domain.entity.Artist;
import com.cengo.muzayedebackendv2.domain.entity.enums.AssetDomainType;
import com.cengo.muzayedebackendv2.domain.request.ArtistDescriptionVideoRequest;
import com.cengo.muzayedebackendv2.domain.request.ArtistSaveRequest;
import com.cengo.muzayedebackendv2.domain.response.ArtistResponse;
import com.cengo.muzayedebackendv2.domain.response.AssetResponse;
import com.cengo.muzayedebackendv2.mapper.ArtistMapper;
import com.cengo.muzayedebackendv2.repository.ArtistRepository;
import com.cengo.muzayedebackendv2.service.base.BaseEntityService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;
import java.util.stream.IntStream;

@Service
public class ArtistService extends BaseEntityService<Artist, ArtistRepository> {

    private final AssetService assetService;
    private final ArtistBiographyVideoService videoService;
    private final ArtistMapper artistMapper;

    protected ArtistService(ArtistRepository repository, AssetService assetService, ArtistBiographyVideoService videoService, ArtistMapper artistMapper) {
        super(repository);
        this.assetService = assetService;
        this.videoService = videoService;
        this.artistMapper = artistMapper;
    }

    @Transactional
    public ArtistResponse saveArtist(ArtistSaveRequest request, MultipartFile profileImage, List<MultipartFile> images) {
        Artist artist = save(artistMapper.convertToArtist(request));

        AssetResponse profileImageAsset = saveArtistProfileImage(profileImage, artist.getId());
        saveArtistWorkImages(images, artist.getId());
        saveArtistVideos(request.descriptionVideos(), artist.getId());

        return artistMapper.convertToArtistResponse(artist, profileImageAsset);
    }


    private AssetResponse saveArtistProfileImage(MultipartFile profileImage, UUID artistId) {
        return assetService.saveAsset(
                SaveAssetDTO.builder()
                        .referenceId(artistId)
                        .file(profileImage)
                        .domainType(AssetDomainType.ARTIST_PROFILE)
                        .build()
        );
    }

    private void saveArtistWorkImages(List<MultipartFile> images, UUID artistId) {
        List<SaveAssetDTO> assetsToSave = IntStream.range(0, images.size())
                .mapToObj( index ->
                        SaveAssetDTO.builder()
                                .referenceId(artistId)
                                .file(images.get(index))
                                .domainType(AssetDomainType.ARTIST_WORK)
                                .orderNo(index + 1)
                                .build()
                ).toList();

        assetService.createAssets(assetsToSave);
    }

    private void saveArtistVideos(List<ArtistDescriptionVideoRequest> videos, UUID artistId) {
        List<SaveVideoDTO> videosToSave = IntStream.range(0, videos.size())
                .mapToObj(index ->
                        SaveVideoDTO.builder()
                                .artistId(artistId)
                                .header(videos.get(index).header())
                                .url(videos.get(index).url())
                                .order(index + 1)
                                .build()
                ).toList();

        videoService.saveVideos(videosToSave);
    }
}
