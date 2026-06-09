package com.pubsub.service;

import com.pubsub.model.Message;
import com.pubsub.model.SubscriberInfo;
import com.pubsub.model.Subscription;
import com.pubsub.model.Topic;
import com.pubsub.store.SubscriberStore;
import com.pubsub.store.SubscriptionStore;
import com.pubsub.store.TopicStore;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SubscriberServiceTest {

    private SubscriberStore subscriberStore;
    private SubscriptionStore subscriptionStore;
    private TopicStore topicStore;
    private SubscriberService subscriberService;

    @BeforeEach
    void setUp() {
        subscriberStore = new SubscriberStore();
        subscriptionStore = new SubscriptionStore();
        topicStore = new TopicStore();
        subscriberService =
                new SubscriberService(subscriberStore, subscriptionStore, topicStore);
    }

    @Test
    void consumesMessageAtSubscriptionOffset() {
        Message firstMessage = new Message("message-1", "first");
        Message secondMessage = new Message("message-2", "second");
        Subscription subscription = new Subscription("subscriber-1", "topic-1", 1);

        subscriberStore.save(new SubscriberInfo("subscriber-1", "one@example.com", "Subscriber"));
        subscriptionStore.save(subscription);
        topicStore.save(
                new Topic("topic-1", new ArrayList<>(List.of(firstMessage, secondMessage))));

        Message consumedMessage = subscriberService.consume("subscriber-1", "topic-1");

        assertEquals(secondMessage, consumedMessage);
        assertEquals(2, subscriptionStore.get("subscriber-1", "topic-1").getOffset());
    }

    @Test
    void rejectsBlankSubscriberId() {
        assertThrows(
                IllegalArgumentException.class,
                () -> subscriberService.consume(" ", "topic-1"));
    }

    @Test
    void rejectsMissingSubscription() {
        subscriberStore.save(new SubscriberInfo("subscriber-1", "one@example.com", "Subscriber"));

        assertThrows(
                NoSuchElementException.class,
                () -> subscriberService.consume("subscriber-1", "topic-1"));
    }

    @Test
    void rejectsOffsetWithoutAvailableMessage() {
        Subscription subscription = new Subscription("subscriber-1", "topic-1", 1);
        subscriberStore.save(new SubscriberInfo("subscriber-1", "one@example.com", "Subscriber"));
        subscriptionStore.save(subscription);
        topicStore.save(new Topic("topic-1", new ArrayList<>()));

        assertThrows(
                NoSuchElementException.class,
                () -> subscriberService.consume("subscriber-1", "topic-1"));
    }

    @Test
    void addsSubscriberInfoAndMultipleSubscriptions() {
        subscriberService.addSubscriber("subscriber-1", "topic-1");
        subscriberService.addSubscriber("subscriber-1", "topic-2");

        assertEquals("subscriber-1", subscriberStore.get("subscriber-1").getSubscriberId());
        assertEquals(0, subscriptionStore.get("subscriber-1", "topic-1").getOffset());
        assertEquals(0, subscriptionStore.get("subscriber-1", "topic-2").getOffset());
    }

    @Test
    void removesSubscriberInfoAndAllSubscriptions() {
        subscriberService.addSubscriber("subscriber-1", "topic-1");
        subscriberService.addSubscriber("subscriber-1", "topic-2");

        subscriberService.removeSubscriber("subscriber-1");

        assertEquals(null, subscriberStore.get("subscriber-1"));
        assertEquals(null, subscriptionStore.get("subscriber-1", "topic-1"));
        assertEquals(null, subscriptionStore.get("subscriber-1", "topic-2"));
    }
}
