package com.cengo.muzayedebackendv2.controller;

import com.cengo.muzayedebackendv2.domain.request.UserSaveRequest;
import com.cengo.muzayedebackendv2.domain.response.UserResponse;
import com.cengo.muzayedebackendv2.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<UserResponse> save(@RequestBody @Valid UserSaveRequest userSaveRequest) {
        UserResponse user = userService.saveUser(userSaveRequest);
        return ResponseEntity.ok(user);
    }


}
