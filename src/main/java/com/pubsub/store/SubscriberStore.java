package com.pubsub.store;

import com.pubsub.model.SubscriberInfo;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class SubscriberStore {

    private final Map<String, SubscriberInfo> subscribersById;

    public SubscriberStore() {
        this.subscribersById = new ConcurrentHashMap<>();
    }

    public void save(SubscriberInfo subscriberInfo) {
        subscribersById.put(subscriberInfo.getSubscriberId(), subscriberInfo);
    }

    public SubscriberInfo saveIfAbsent(SubscriberInfo subscriberInfo) {
        SubscriberInfo existingSubscriber =
                subscribersById.putIfAbsent(subscriberInfo.getSubscriberId(), subscriberInfo);
        return existingSubscriber == null ? subscriberInfo : existingSubscriber;
    }

    public SubscriberInfo get(String subscriberId) {
        return subscribersById.get(subscriberId);
    }

    public SubscriberInfo remove(String subscriberId) {
        return subscribersById.remove(subscriberId);
    }
}
