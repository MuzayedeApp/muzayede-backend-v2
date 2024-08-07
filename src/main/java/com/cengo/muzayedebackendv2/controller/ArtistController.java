package com.cengo.muzayedebackendv2.controller;

import com.cengo.muzayedebackendv2.domain.request.ArtistSaveRequest;
import com.cengo.muzayedebackendv2.domain.response.ArtistResponse;
import com.cengo.muzayedebackendv2.security.permission.AdminRole;
import com.cengo.muzayedebackendv2.service.ArtistService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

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
}
