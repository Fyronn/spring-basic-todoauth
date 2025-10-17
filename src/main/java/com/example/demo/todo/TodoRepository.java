package com.example.demo.todo;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TodoRepository extends JpaRepository<Todo, Long> {

    List<Todo> findAllByOwnerOrderByCreatedAtDesc(String owner);

    Optional<Todo> findByIdAndOwner(Long id, String owner);

    boolean existsByIdAndOwner(Long id, String owner);

    void deleteByIdAndOwner(Long id, String owner);






}
