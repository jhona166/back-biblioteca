package org.example.dto;

public class OllamaChatResponse {
    public Message message;

    public static class Message {
        public String role;
        public String content;
    }
}