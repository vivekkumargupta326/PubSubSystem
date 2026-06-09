package com.pubsub.model;

public class Subscription {

    private String subscriberId;
    private String topicId;
    private int offset;

    public Subscription(String subscriberId, String topicId, int offset) {
        this.subscriberId = subscriberId;
        this.topicId = topicId;
        this.offset = offset;
    }

    public String getSubscriberId() {
        return subscriberId;
    }

    public void setSubscriberId(String subscriberId) {
        this.subscriberId = subscriberId;
    }

    public String getTopicId() {
        return topicId;
    }

    public void setTopicId(String topicId) {
        this.topicId = topicId;
    }

    public int getOffset() {
        return offset;
    }

    public void setOffset(int offset) {
        this.offset = offset;
    }
}
