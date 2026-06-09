package com.pubsub.model;

import java.util.List;

public class Topic {

    private String topicId;
    private List<Message> messages;

    public Topic(String topicId, List<Message> messages) {
        this.topicId = topicId;
        this.messages = messages;
    }

    public String getTopicId() {
        return topicId;
    }

    public void setTopicId(String topicId) {
        this.topicId = topicId;
    }

    public List<Message> getMessages() {
        return messages;
    }

    public void setMessages(List<Message> messages) {
        this.messages = messages;
    }
}
