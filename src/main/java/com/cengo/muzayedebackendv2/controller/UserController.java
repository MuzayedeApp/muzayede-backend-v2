package com.cengo.muzayedebackendv2.controller;

import com.cengo.muzayedebackendv2.domain.request.UserSaveRequest;
import com.cengo.muzayedebackendv2.domain.request.UserUpdatePasswordRequest;
import com.cengo.muzayedebackendv2.domain.request.UserUpdateRequest;
import com.cengo.muzayedebackendv2.domain.response.user.UserResponse;
import com.cengo.muzayedebackendv2.security.UserPrincipal;
import com.cengo.muzayedebackendv2.security.permission.PermitAll;
import com.cengo.muzayedebackendv2.security.permission.UserRole;
import com.cengo.muzayedebackendv2.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;


    @PermitAll
    @PostMapping
    public ResponseEntity<UserResponse> save(@RequestBody @Valid UserSaveRequest userSaveRequest) {
        return ResponseEntity.ok(userService.saveUser(userSaveRequest));
    }

    @UserRole
    @GetMapping("/me")
    public ResponseEntity<UserResponse> getMe(@AuthenticationPrincipal UserPrincipal user) {
        return ResponseEntity.ok(userService.getUserResponseById(user.getUserId()));
    }

    @UserRole
    @PatchMapping
    public ResponseEntity<UserResponse> update(@AuthenticationPrincipal UserPrincipal user,
                                               @RequestBody @Valid UserUpdateRequest userUpdateRequest) {
        return ResponseEntity.ok(userService.updateUser(user.getUserId(), userUpdateRequest));
    }

    @UserRole
    @PatchMapping("/password")
    public ResponseEntity<UserResponse> updatePassword(@AuthenticationPrincipal UserPrincipal user,
                                                       @RequestBody @Valid UserUpdatePasswordRequest userUpdatePasswordRequest) {
        return ResponseEntity.ok(userService.updateUserPassword(user.getUserId(), userUpdatePasswordRequest));
    }

}
