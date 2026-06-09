package com.pubsub.service;

import com.pubsub.model.Message;
import com.pubsub.model.Topic;
import com.pubsub.store.TopicStore;

import java.util.ArrayList;

public class TopicService {

    private final TopicStore topicStore;

    public TopicService(TopicStore topicStore) {
        this.topicStore = topicStore;
    }

    public void publishToTopic(String topicId, Message message) {
        Topic topic = topicStore.saveIfAbsent(new Topic(topicId, new ArrayList<>()));

        synchronized (topic) {
            if (topic.getMessages() == null) {
                topic.setMessages(new ArrayList<>());
            }
            topic.getMessages().add(message);
        }
    }

    public void deleteTopic(String topicId) {
        topicStore.remove(topicId);
    }
}
