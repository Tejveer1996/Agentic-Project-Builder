package com.lovable.project.entity;

import com.lovable.project.enums.MessageRole;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ChatMessage {
    Long id;

    ChatSession chatSession;
    MessageRole messageRole;

    String content;
    String toolCalls;

    Integer tokenUsed;
    Instant createdAt;
}
