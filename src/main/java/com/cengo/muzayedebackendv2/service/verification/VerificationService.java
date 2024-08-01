package com.cengo.muzayedebackendv2.service.verification;

import com.cengo.muzayedebackendv2.domain.entity.User;
import com.cengo.muzayedebackendv2.domain.entity.verification.VerificationToken;
import com.cengo.muzayedebackendv2.repository.VerificationRepository;
import com.cengo.muzayedebackendv2.service.mail.MailTemplateService;
import org.springframework.stereotype.Service;

@Service
public class VerificationService {
    private final VerificationRepository verificationRepository;
    private final MailTemplateService mailTemplateService;

    public VerificationService(VerificationRepository verificationRepository, MailTemplateService mailTemplateService) {
        this.verificationRepository = verificationRepository;
        this.mailTemplateService = mailTemplateService;
    }

    public void sendVerificationRequest(User user) {
        VerificationToken verificationToken = new VerificationToken(user.getId());
        verificationRepository.save(verificationToken);
        mailTemplateService.sendVerificationMail(user.getEmail(), verificationToken.getToken(), user.getId());
    }
}
