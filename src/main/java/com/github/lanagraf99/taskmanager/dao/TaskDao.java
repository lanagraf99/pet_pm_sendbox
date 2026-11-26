package com.github.lanagraf99.taskmanager.dao;

import com.github.lanagraf99.taskmanager.model.Task;

import java.util.List;

public interface TaskDao {

    void save(Task task);

    Task findById(Long id);

    List<Task> findAll();

    List<Task> findByCategory(String category);

    void update(Task task);

    void delete(Long id);
}