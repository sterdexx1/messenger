package com.project.messenger.service;

import com.project.messenger.dto.MessageForm;
import com.project.messenger.enums.AuthLogEnum;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.AllArgsConstructor;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
public class MessageService {

    private final JavaMailSender mailSender;
    private final AuthLogService authLogService;

    @Transactional
    public void sendMessage(MessageForm form) {
        try {
            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper message = new MimeMessageHelper(mimeMessage, true);
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

            message.setTo(form.getEmail());
            message.setSubject("Новое сообщение от пользователя");
            message.setText(form.getText(), true);

            mailSender.send(mimeMessage);
            authLogService.logEvent(authentication.getName(), AuthLogEnum.SUCCESS, "Сообщение успешно отправлено");
        } catch (MessagingException e) {
            authLogService.logEvent("", AuthLogEnum.FAILED, "Ошибка при отправке сообщения");
            throw new RuntimeException("Ошибка при отправке сообщения", e);
        }
    }
}