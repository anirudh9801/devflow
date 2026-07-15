package com.devflow.repository;

import com.devflow.model.Category;
import com.devflow.model.Status;
import com.devflow.model.Task;

import java.util.List;

public interface TaskRepository {
    Task save(Task task);

    List<Task> findAll();

    Task findById(Long id);

    boolean deleteById(Long id);

    List<Task> searchByTitle(String keyword);

    List<Task> findByCategory(Category category);

    List<Task> findByStatus(Status status);

    List<Task> findByTag(String tag);

}
