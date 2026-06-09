package com.pubsub.model;

public class SubscriberInfo {

    private String subscriberId;
    private String subscriberEmail;
    private String subscriberName;

    public SubscriberInfo(
            String subscriberId,
            String subscriberEmail,
            String subscriberName) {
        this.subscriberId = subscriberId;
        this.subscriberEmail = subscriberEmail;
        this.subscriberName = subscriberName;
    }

    public String getSubscriberId() {
        return subscriberId;
    }

    public void setSubscriberId(String subscriberId) {
        this.subscriberId = subscriberId;
    }

    public String getSubscriberEmail() {
        return subscriberEmail;
    }

    public void setSubscriberEmail(String subscriberEmail) {
        this.subscriberEmail = subscriberEmail;
    }

    public String getSubscriberName() {
        return subscriberName;
    }

    public void setSubscriberName(String subscriberName) {
        this.subscriberName = subscriberName;
    }
}
