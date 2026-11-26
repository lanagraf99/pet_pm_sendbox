package com.github.lanagraf99.taskmanager.service;

import com.github.lanagraf99.taskmanager.dao.TaskDao;
import com.github.lanagraf99.taskmanager.model.Task;

import java.util.List;

public class TaskService {

    private final TaskDao taskDao;

    public TaskService(TaskDao taskDao) {
        this.taskDao = taskDao;
    }

    public void createTask(String shortName, String description, String category) {
        Task task = new Task(shortName, description, category);
        taskDao.save(task);
    }

    public Task getTask(Long id) {
        return taskDao.findById(id);
    }

    public List<Task> getAllTasks() {
        return taskDao.findAll();
    }

    public List<Task> getTaskByCategory(String category) {
        return taskDao.findByCategory(category);
    }

    public void updateTask(Task task) {
        taskDao.update(task);
    }

    public void deleteTask(Long id) {
        taskDao.delete(id);
    }
}
