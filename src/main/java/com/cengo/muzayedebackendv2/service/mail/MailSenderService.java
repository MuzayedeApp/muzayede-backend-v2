package com.cengo.muzayedebackendv2.service.mail;

import com.cengo.muzayedebackendv2.exception.MailNotSendException;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.io.UnsupportedEncodingException;

@Service
public class MailSenderService {
    @Value("${spring.mail.from}")
    private String mailFrom;

    @Value("${spring.mail.from.name}")
    private String mailFromName;

    private final JavaMailSender mailSender;
    private final Logger logger = LoggerFactory.getLogger(MailSenderService.class);


    public MailSenderService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Async
    public void sendEmail(String email, String subject, String htmlBody) {
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper messageHelper = new MimeMessageHelper(message);

        try{
            messageHelper.setFrom(mailFrom, mailFromName);
            messageHelper.setTo(email);
            messageHelper.setSubject(subject);
            messageHelper.setText(htmlBody, true);
        }catch (MessagingException | UnsupportedEncodingException e){
            logger.error(e.toString());
            throw new MailNotSendException();
        }

        mailSender.send(message);
    }
}
