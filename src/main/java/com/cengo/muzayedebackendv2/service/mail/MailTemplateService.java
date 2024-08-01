package com.cengo.muzayedebackendv2.service.mail;

import com.cengo.muzayedebackendv2.domain.enums.MailTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class MailTemplateService {
    @Value("${spring.mail.access.url}")
    private String baseUrl;

    private final SpringTemplateEngine thymeleafTemplateEngine;
    private final MailSenderService mailSenderService;

    public MailTemplateService(SpringTemplateEngine thymeleafTemplateEngine, MailSenderService mailSenderService) {
        this.thymeleafTemplateEngine = thymeleafTemplateEngine;
        this.mailSenderService = mailSenderService;
    }


    public void sendVerificationMail(String email, UUID token, UUID userId) {
        Map<String, Object> variables = new HashMap<>();
        variables.put("URL", baseUrl + "verify/" + userId + '/' + token);

        MailTemplate template = MailTemplate.VERIFICATION_MAIL;
        String htmlBody = getHtmlBody(template, variables);
        String subject = template.getSubject();

        mailSenderService.sendEmail(email, subject, htmlBody);
    }

    private String getHtmlBody(MailTemplate template, Map<String, Object> variables) {
        Context thymeleafContext = new Context();
        variables.forEach(thymeleafContext::setVariable);

        return thymeleafTemplateEngine.process(template.getFileName(), thymeleafContext);
    }
}
