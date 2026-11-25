package org.example;

public class NotificationTemplate {
        private String templateId;
        private String subject;
        private String body;

        public NotificationTemplate(String templateId, String subject, String body) {
            this.templateId = templateId;
            this.body = body;
            this.subject = subject;
        }


    public String getTemplateId() {
            return templateId;
    }


    public String getBody() {
            return body;
    }

    public String getSubject() {
           return subject;
    }
}
