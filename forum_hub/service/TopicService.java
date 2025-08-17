package com.alura.forum_hub.service;



import com.alura.forum_hub.DTO.TopicRequest;
import com.alura.forum_hub.DTO.TopicResponse;
import com.alura.forum_hub.exception.ResourceNotFoundException;
import com.alura.forum_hub.modelo.Topic;
import com.alura.forum_hub.repository.TopicRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TopicService {

    private final TopicRepository repository;

    public TopicService(TopicRepository repository) {
        this.repository = repository;
    }

    public TopicResponse create(TopicRequest request) {
        Topic topic = Topic.builder()
                .title(request.title())
                .content(request.content())
                .author(request.author())
                .build();
        repository.save(topic);
        return toResponse(topic);
    }

    public List<TopicResponse> getAll() {
        return repository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public TopicResponse getById(Long id) {
        Topic topic = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tópico não encontrado"));
        return toResponse(topic);
    }

    public TopicResponse update(Long id, TopicRequest request) {
        Topic topic = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tópico não encontrado"));
        topic.setTitle(request.title());
        topic.setContent(request.content());
        topic.setAuthor(request.author());
        repository.save(topic);
        return toResponse(topic);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Tópico não encontrado");
        }
        repository.deleteById(id);
    }

    private TopicResponse toResponse(Topic topic) {
        return new TopicResponse(
                topic.getId(),
                topic.getTitle(),
                topic.getContent(),
                topic.getAuthor(),
                topic.getCreatedAt()
        );
    }
}
