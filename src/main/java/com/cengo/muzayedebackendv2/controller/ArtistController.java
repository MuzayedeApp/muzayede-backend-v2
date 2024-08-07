package com.cengo.muzayedebackendv2.controller;

import com.cengo.muzayedebackendv2.domain.request.ArtistSaveRequest;
import com.cengo.muzayedebackendv2.domain.request.ArtistUpdateRequest;
import com.cengo.muzayedebackendv2.domain.response.ArtistResponse;
import com.cengo.muzayedebackendv2.security.permission.AdminRole;
import com.cengo.muzayedebackendv2.service.ArtistService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/artists")
@RequiredArgsConstructor
public class ArtistController {

    private final ArtistService artistService;

    @AdminRole
    @PostMapping
    public ResponseEntity<ArtistResponse> save(@RequestPart @Valid ArtistSaveRequest artistSaveRequest,
                                               @RequestPart MultipartFile profileImage,
                                               @RequestPart List<MultipartFile> images) {
        return ResponseEntity.ok(artistService.saveArtist(artistSaveRequest, profileImage, images));
    }

    @AdminRole
    @PutMapping("/{artistId}")
    public ResponseEntity<ArtistResponse> update(@PathVariable UUID artistId,
                                                 @RequestBody @Valid ArtistUpdateRequest artistUpdateRequest) {
        return ResponseEntity.ok(artistService.updateArtist(artistId, artistUpdateRequest));
    }
}
