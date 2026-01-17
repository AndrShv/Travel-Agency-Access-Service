package com.example.project.service;


import com.example.project.dto.MessageDto;
import com.example.project.entity.Message;
import com.example.project.exceptions.InvalidRecipientException;
import com.example.project.interfaces.MessageService;
import com.example.project.mappers.MessageMapper;
import com.example.project.repository.MessageRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
@Slf4j
@Service
@RequiredArgsConstructor
public class MessageServiceImpl implements MessageService {

    private final MessageRepository messageRepository;
    private final JavaMailSender mailSender;
    private final MessageMapper messageMapper;

    @Override
    public MessageDto sendMessage(MessageDto messageDto) {
        log.info("Попытка отправить сообщение от пользователя ID: {}", messageDto.getUserId());
        Message message = messageMapper.toEntity(messageDto);
        message.setSentAt(LocalDateTime.now());
        log.info("✅ Сообщение успешно отправлено от пользователя ID: {}", messageDto.getUserId());
        return messageMapper.toDto(messageRepository.save(message));
    }

    @Override
    public List<MessageDto> getUserMessages(UUID userId) {
        log.info("Попытка получить сообщения для пользователя ID: {}", userId);

        List<MessageDto> messages = messageRepository.findByUserId(userId).stream()
                .map(messageMapper::toDto)
                .toList();

        log.info("✅ Успешно получено {} сообщений для пользователя ID: {}", messages.size(), userId);
        return messages;
    }

    @Override
    public void sendEmail(String recipientEmail, String subject, String content) {
        log.info("Попытка отправить email: Recipient={}, Subject='{}'", recipientEmail, subject);

        if (recipientEmail == null || recipientEmail.isBlank()) {
            log.warn("⚠️ Отправка email отклонена: Email адрес получателя пуст");
            throw new InvalidRecipientException("Email адрес получателя не может быть пустым.");
        }

        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(recipientEmail);
            message.setSubject(subject);
            message.setText(content);
            mailSender.send(message);

            log.info("✅ Email успешно отправлен: Recipient={}", recipientEmail);
        } catch (Exception e) {
            log.error("⚠️ Ошибка при отправке email на {}: {}", recipientEmail, e.getMessage(), e);
            throw new RuntimeException("Не удалось отправить email", e);
        }
    }
}
