package com.alura.forum_hub.repository;


import com.alura.forum_hub.modelo.Topic;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TopicRepository extends JpaRepository<Topic, Long> {
}