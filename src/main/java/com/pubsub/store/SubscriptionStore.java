package com.pubsub.store;

import com.pubsub.model.Subscription;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class SubscriptionStore {

    private static final String KEY_SEPARATOR = ":";

    private final Map<String, Subscription> subscriptionsBySubscriberAndTopic;

    public SubscriptionStore() {
        this.subscriptionsBySubscriberAndTopic = new ConcurrentHashMap<>();
    }

    public void save(Subscription subscription) {
        subscriptionsBySubscriberAndTopic.put(
                createKey(subscription.getSubscriberId(), subscription.getTopicId()),
                subscription);
    }

    public Subscription get(String subscriberId, String topicId) {
        return subscriptionsBySubscriberAndTopic.get(createKey(subscriberId, topicId));
    }

    public Subscription remove(String subscriberId, String topicId) {
        return subscriptionsBySubscriberAndTopic.remove(createKey(subscriberId, topicId));
    }

    public void removeBySubscriberId(String subscriberId) {
        subscriptionsBySubscriberAndTopic.forEach((key, subscription) -> {
            if (subscriberId.equals(subscription.getSubscriberId())) {
                subscriptionsBySubscriberAndTopic.remove(key, subscription);
            }
        });
    }

    private String createKey(String subscriberId, String topicId) {
        return subscriberId + KEY_SEPARATOR + topicId;
    }
}
