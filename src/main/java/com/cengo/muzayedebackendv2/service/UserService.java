package com.cengo.muzayedebackendv2.service;

import com.cengo.muzayedebackendv2.domain.entity.User;
import com.cengo.muzayedebackendv2.domain.request.UserSaveRequest;
import com.cengo.muzayedebackendv2.domain.response.UserResponse;
import com.cengo.muzayedebackendv2.mapper.UserMapper;
import com.cengo.muzayedebackendv2.repository.UserRepository;
import com.cengo.muzayedebackendv2.service.base.BaseEntityService;
import com.cengo.muzayedebackendv2.service.verification.VerificationService;
import org.springframework.stereotype.Service;

import java.util.UUID;


@Service
public class UserService extends BaseEntityService<User, UserRepository> {
    private final VerificationService verificationService;

    private static final UserMapper userMapper = UserMapper.INSTANCE;


    protected UserService(UserRepository repository, VerificationService verificationService) {
        super(repository);
        this.verificationService = verificationService;
    }

    public UserResponse saveUser(UserSaveRequest userSaveRequest) {
        User user = userMapper.convertToUser(userSaveRequest);

        User savedUser = save(user);
        verificationService.sendVerificationRequest(savedUser);
        return userMapper.convertToUserResponse(savedUser);
    }

    public void resendVerification(UUID userId) {
        User user = getById(userId);
        verificationService.sendVerificationRequest(user);
    }

}
