package com.alura.forum_hub.controller;



import com.alura.forum_hub.DTO.TopicRequest;
import com.alura.forum_hub.DTO.TopicResponse;
import com.alura.forum_hub.service.TopicService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/topics")
public class TopicoControle {

    private final TopicService service;

    public TopicoControle(TopicService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TopicResponse create(@Valid @RequestBody TopicRequest request) {
        return service.create(request);
    }

    @GetMapping
    public List<TopicResponse> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public TopicResponse getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public TopicResponse update(@PathVariable Long id, @Valid @RequestBody TopicRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
