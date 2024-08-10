package com.cengo.muzayedebackendv2.service;

import com.cengo.muzayedebackendv2.domain.dto.SendVerificationDTO;
import com.cengo.muzayedebackendv2.domain.entity.User;
import com.cengo.muzayedebackendv2.domain.request.UserSaveRequest;
import com.cengo.muzayedebackendv2.domain.request.UserUpdateRequest;
import com.cengo.muzayedebackendv2.domain.response.UserLoginResponse;
import com.cengo.muzayedebackendv2.domain.response.UserResponse;
import com.cengo.muzayedebackendv2.exception.BadRequestException;
import com.cengo.muzayedebackendv2.exception.message.LoginErrorMessage;
import com.cengo.muzayedebackendv2.mapper.UserMapper;
import com.cengo.muzayedebackendv2.repository.UserRepository;
import com.cengo.muzayedebackendv2.security.UserPrincipal;
import com.cengo.muzayedebackendv2.service.base.BaseEntityService;
import com.cengo.muzayedebackendv2.service.verification.VerificationService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;


@Service
public class UserService extends BaseEntityService<User, UserRepository> {
    private final VerificationService verificationService;
    private final UserMapper userMapper;


    protected UserService(UserRepository repository, VerificationService verificationService, UserMapper userMapper) {
        super(repository);
        this.verificationService = verificationService;
        this.userMapper = userMapper;
    }

    @Transactional
    public UserResponse saveUser(UserSaveRequest userSaveRequest) {
        User user = save(userMapper.convertToUser(userSaveRequest));

        SendVerificationDTO request = userMapper.convertToVerificationRequest(user);
        verificationService.sendVerificationRequest(request);
        return userMapper.convertToUserResponse(user);
    }

    @Transactional
    public UserResponse updateUser(UUID userId, UserUpdateRequest userUpdateRequest) {
        User user = getById(userId);
        userMapper.updateUser(user, userUpdateRequest);

        return userMapper.convertToUserResponse(save(user));
    }

    public UserResponse getUserById(UUID id) {
        return userMapper.convertToUserResponse(getById(id));
    }

    public UserLoginResponse getLoggedInUser(UUID userId) {
        return userMapper.convertToUserLogin(getById(userId));
    }

    public UserPrincipal getUserByEmail(String email) {
        User user = getRepository().findByEmailIgnoreCase(email).orElseThrow(() -> new BadRequestException(LoginErrorMessage.INVALID_MAIL));
        return userMapper.convertToUserPrincipal(user);
    }


    public void resendVerification(UUID userId) {
        User user = getById(userId);
        SendVerificationDTO request = userMapper.convertToVerificationRequest(user);
        verificationService.sendVerificationRequest(request);
    }

}
