package com.example.project.interfaces;



import com.example.project.dto.MessageDto;

import java.util.List;
import java.util.UUID;

public interface MessageService {
    MessageDto sendMessage(MessageDto messageDto);
    List<MessageDto> getUserMessages(UUID userId);
    void sendEmail(String recipientEmail, String subject, String content);

}

