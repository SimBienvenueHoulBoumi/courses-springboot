package com.simdev.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.simdev.demo.models.Tasks;

public interface TasksRepository extends JpaRepository<Tasks, String> {
    Optional<Tasks> findByName(String name);
}
