package com.pubsub.service;

import com.pubsub.model.Message;
import com.pubsub.model.SubscriberInfo;
import com.pubsub.model.Subscription;
import com.pubsub.model.Topic;
import com.pubsub.store.SubscriberStore;
import com.pubsub.store.SubscriptionStore;
import com.pubsub.store.TopicStore;

import java.util.List;
import java.util.NoSuchElementException;

public class SubscriberService {

    private static final int INITIAL_OFFSET = 0;

    private final SubscriberStore subscriberStore;
    private final SubscriptionStore subscriptionStore;
    private final TopicStore topicStore;

    public SubscriberService(
            SubscriberStore subscriberStore,
            SubscriptionStore subscriptionStore,
            TopicStore topicStore) {
        this.subscriberStore = subscriberStore;
        this.subscriptionStore = subscriptionStore;
        this.topicStore = topicStore;
    }

    public synchronized void addSubscriber(String subscriberId, String topicId) {
        validateId(subscriberId, "subscriberId");
        validateId(topicId, "topicId");

        subscriberStore.saveIfAbsent(new SubscriberInfo(subscriberId, null, null));
        Subscription subscription = new Subscription(subscriberId, topicId, INITIAL_OFFSET);
        subscriptionStore.save(subscription);
    }

    public synchronized void removeSubscriber(String subscriberId) {
        validateId(subscriberId, "subscriberId");

        subscriberStore.remove(subscriberId);
        subscriptionStore.removeBySubscriberId(subscriberId);
    }

    public Message consume(String subscriberId, String topicId) {
        validateId(subscriberId, "subscriberId");
        validateId(topicId, "topicId");

        if (subscriberStore.get(subscriberId) == null) {
            throw new NoSuchElementException("Subscriber not found: " + subscriberId);
        }

        Subscription subscription = subscriptionStore.get(subscriberId, topicId);
        if (subscription == null) {
            throw new NoSuchElementException(
                    "Subscription not found for subscriberId "
                            + subscriberId
                            + " and topicId "
                            + topicId);
        }

        Topic topic = topicStore.get(topicId);
        if (topic == null) {
            throw new NoSuchElementException("Topic not found: " + topicId);
        }

        synchronized (subscription) {
            synchronized (topic) {
                List<Message> messages = topic.getMessages();
                int offset = subscription.getOffset();

                if (messages == null || offset < 0 || offset >= messages.size()) {
                    throw new NoSuchElementException(
                            "No message available at offset " + offset + " for topic " + topicId);
                }

                Message message = messages.get(offset);
                subscription.setOffset(offset + 1);
                System.out.println(message.getContent());
                return message;
            }
        }
    }

    private void validateId(String id, String fieldName) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException(fieldName + " must not be blank");
        }
    }
}
