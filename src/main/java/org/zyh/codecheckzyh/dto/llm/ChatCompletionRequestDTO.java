package org.zyh.codecheckzyh.dto.llm;


import java.util.List;

public class ChatCompletionRequestDTO {


    private String model;
    private List<Prompt> messages;

    public static class Prompt {
        private String role;
        private String content;

        public Prompt() {
        }

        public Prompt(String role, String content) {
            this.role = role;
            this.content = content;
        }

        public String getRole() {
            return role;
        }

        public void setRole(String role) {
            this.role = role;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }

    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setMessages(List<Prompt> messages) {
        this.messages = messages;
    }

    public String getModel() {
        return model;
    }


    public List<Prompt> getMessages() {
        return messages;
    }

}
