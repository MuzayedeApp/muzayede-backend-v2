package com.cengo.muzayedebackendv2.service.mail;

import com.cengo.muzayedebackendv2.domain.entity.User;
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

    @Value("${spring.mail.logo.url}")
    private String logoUrl;

    private final SpringTemplateEngine thymeleafTemplateEngine;
    private final MailSenderService mailSenderService;

    public MailTemplateService(SpringTemplateEngine thymeleafTemplateEngine, MailSenderService mailSenderService) {
        this.thymeleafTemplateEngine = thymeleafTemplateEngine;
        this.mailSenderService = mailSenderService;
    }


    public void sendVerificationMail(User user, UUID token) {
        Map<String, Object> variables = new HashMap<>();
        variables.put("NAME", user.getFullName());
        variables.put("LOGO_URL", logoUrl);
        variables.put("URL", baseUrl + "verify/" + user.getId() + '/' + token);

        MailTemplate template = MailTemplate.VERIFICATION_MAIL;
        String htmlBody = getHtmlBody(template, variables);
        String subject = template.getSubject();

        mailSenderService.sendEmail(user.getEmail(), subject, htmlBody);
    }

    private String getHtmlBody(MailTemplate template, Map<String, Object> variables) {
        Context thymeleafContext = new Context();
        variables.forEach(thymeleafContext::setVariable);

        return thymeleafTemplateEngine.process(template.getFileName(), thymeleafContext);
    }
}
