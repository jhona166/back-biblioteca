package org.example.dto;

import java.util.List;

public class OllamaChatRequest {
    public String model;
    public List<Message> messages;
    public boolean stream = false;

    public static class Message {
        public String role;     // "system" | "user" | "assistant"
        public String content;

        public Message() {}
        public Message(String role, String content) {
            this.role = role;
            this.content = content;
        }
    }
}