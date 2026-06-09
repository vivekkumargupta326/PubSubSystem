package com.pubsub.store;

import com.pubsub.model.Topic;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class TopicStore {

    private final Map<String, Topic> topicsById;

    public TopicStore() {
        this.topicsById = new ConcurrentHashMap<>();
    }

    public void save(Topic topic) {
        topicsById.put(topic.getTopicId(), topic);
    }

    public Topic saveIfAbsent(Topic topic) {
        Topic existingTopic = topicsById.putIfAbsent(topic.getTopicId(), topic);
        return existingTopic == null ? topic : existingTopic;
    }

    public Topic get(String topicId) {
        return topicsById.get(topicId);
    }

    public Topic remove(String topicId) {
        return topicsById.remove(topicId);
    }
}
