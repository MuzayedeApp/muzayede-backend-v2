package com.cengo.muzayedebackendv2.controller;

import com.cengo.muzayedebackendv2.domain.request.ArtistSaveRequest;
import com.cengo.muzayedebackendv2.domain.request.ArtistUpdateRequest;
import com.cengo.muzayedebackendv2.domain.response.ArtistDetailResponse;
import com.cengo.muzayedebackendv2.domain.response.ArtistListResponse;
import com.cengo.muzayedebackendv2.domain.response.ArtistNameResponse;
import com.cengo.muzayedebackendv2.domain.response.ArtistResponse;
import com.cengo.muzayedebackendv2.domain.validation.IsDeletableArtist;
import com.cengo.muzayedebackendv2.security.permission.AdminRole;
import com.cengo.muzayedebackendv2.security.permission.UserRole;
import com.cengo.muzayedebackendv2.service.ArtistService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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
                                               @RequestPart(required = false) MultipartFile profileImage,
                                               @RequestPart(required = false) List<MultipartFile> assets) {
        return ResponseEntity.ok(artistService.saveArtist(artistSaveRequest, profileImage, assets));
    }

    @AdminRole
    @PutMapping("/{artistId}")
    public ResponseEntity<ArtistResponse> update(@PathVariable UUID artistId,
                                                 @RequestBody @Valid ArtistUpdateRequest artistUpdateRequest) {
        return ResponseEntity.ok(artistService.updateArtist(artistId, artistUpdateRequest));
    }

    @AdminRole
    @DeleteMapping("/{artistId}")
    public ResponseEntity<Object> delete(@PathVariable @IsDeletableArtist UUID artistId) {
        artistService.deleteArtist(artistId);
        return ResponseEntity.ok().build();
    }

    @AdminRole
    @GetMapping("/name")
    public ResponseEntity<List<ArtistNameResponse>> getAllArtistNames() {
        return ResponseEntity.ok(artistService.getArtistNames());
    }

    @UserRole
    @GetMapping
    public ResponseEntity<Page<ArtistListResponse>> getAllArtists(Pageable pageable) {
        return ResponseEntity.ok(artistService.getAllArtists(pageable));
    }

    @UserRole
    @GetMapping("/{artistId}")
    public ResponseEntity<ArtistDetailResponse> getArtist(@PathVariable UUID artistId) {
        return ResponseEntity.ok(artistService.getArtistById(artistId));
    }
}
