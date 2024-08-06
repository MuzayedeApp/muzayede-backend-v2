package com.cengo.muzayedebackendv2.service.mail;

import com.cengo.muzayedebackendv2.domain.dto.SendEmailDTO;
import com.cengo.muzayedebackendv2.domain.dto.SendVerificationDTO;
import com.cengo.muzayedebackendv2.domain.enums.MailTemplate;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
@Validated
public class MailTemplateService {
    @Value("${spring.mail.access.url}")
    private String baseUrl;

    @Value("${spring.mail.logo.url}")
    private String logoUrl;

    private final SpringTemplateEngine thymeleafTemplateEngine;
    private final MailSenderService mailSenderService;

    public MailTemplateService(SpringTemplateEngine thymeleafTemplateEngine, MailSenderService mailSenderService) {
        this.thymeleafTemplateEngine = thymeleafTemplateEngine;
        this.mailSenderService = mailSenderService;
    }


    public void sendVerificationMail(@Valid SendVerificationDTO request, UUID token) {
        Map<String, Object> variables = new HashMap<>();
        variables.put("NAME", request.fullName());
        variables.put("LOGO_URL", logoUrl);
        variables.put("URL", baseUrl + "verify/" + request.id() + '/' + token);

        MailTemplate template = MailTemplate.VERIFICATION_MAIL;
        String htmlBody = getHtmlBody(template, variables);
        String subject = template.getSubject();

        SendEmailDTO dto = SendEmailDTO.builder()
                .email(request.email())
                .subject(subject)
                .htmlBody(htmlBody)
                .build();
        mailSenderService.sendEmail(dto);
    }

    private String getHtmlBody(MailTemplate template, Map<String, Object> variables) {
        Context thymeleafContext = new Context();
        variables.forEach(thymeleafContext::setVariable);

        return thymeleafTemplateEngine.process(template.getFileName(), thymeleafContext);
    }
}
