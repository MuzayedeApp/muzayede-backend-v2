package com.cengo.muzayedebackendv2.service;

import com.cengo.muzayedebackendv2.domain.entity.User;
import com.cengo.muzayedebackendv2.domain.request.UserSaveRequest;
import com.cengo.muzayedebackendv2.domain.response.UserLoginResponse;
import com.cengo.muzayedebackendv2.domain.response.UserResponse;
import com.cengo.muzayedebackendv2.exception.BadRequestException;
import com.cengo.muzayedebackendv2.exception.message.ErrorMessage;
import com.cengo.muzayedebackendv2.mapper.UserMapper;
import com.cengo.muzayedebackendv2.repository.UserRepository;
import com.cengo.muzayedebackendv2.security.UserPrincipal;
import com.cengo.muzayedebackendv2.service.base.BaseEntityService;
import com.cengo.muzayedebackendv2.service.verification.VerificationService;
import org.springframework.stereotype.Service;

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

    public UserResponse saveUser(UserSaveRequest userSaveRequest) {
        User user = userMapper.convertToUser(userSaveRequest);

        User savedUser = save(user);
        verificationService.sendVerificationRequest(savedUser);
        return userMapper.convertToUserResponse(savedUser);
    }

    public UserLoginResponse getLoggedInUser(UUID userId) {
        return userMapper.convertToUserLogin(getById(userId));
    }

    public UserPrincipal getUserByEmail(String email) throws BadRequestException {
        User user = getRepository().findByEmailIgnoreCase(email).orElseThrow(() -> new BadRequestException(ErrorMessage.LOGIN_ERROR_INVALID_MAIL));
        return userMapper.convertToUserPrincipal(user);
    }


    public void resendVerification(UUID userId) {
        User user = getById(userId);
        verificationService.sendVerificationRequest(user);
    }

}
