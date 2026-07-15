package com.devflow.repository;

import com.devflow.model.Category;
import com.devflow.model.Status;
import com.devflow.model.Task;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;


@Repository
public class InMemoryTaskRepository implements TaskRepository {
    private final List<Task> tasks = new ArrayList<>();

    @Override
    public Task save(Task task) {
        tasks.add(task);
        return task;
    }

    @Override
    public List<Task> findAll() {
        return new ArrayList<>(tasks);
    }

    @Override
    public Task findById(Long id) {
        for (Task task : tasks) {
            if (task.getId().equals(id)) {
                return task;
            }
        }
        return null;
    }

    @Override
    public boolean deleteById(Long id) {
        Task task = findById(id);
        if (task != null) {
            tasks.remove(task);
            return true;
        }
        return false;
    }

    @Override
    public List<Task> searchByTitle(String keyword) {
        List<Task> result = new ArrayList<>();
        for (Task task : tasks) {
            if (task.getTitle()
                    .toLowerCase()
                    .contains(keyword.toLowerCase())) {
                result.add(task);
            }

        }
        return result;
    }

    @Override
    public List<Task> findByCategory(Category category) {
        List<Task> result = new ArrayList<>();
        for (Task task : tasks) {
            if (task.getCategory()
                    .equals(category)) {
                result.add(task);
            }
        }
        return result;
    }

    @Override
    public List<Task> findByStatus(Status status) {
        List<Task> result = new ArrayList<>();
        for (Task task : tasks) {
            if (task.getStatus()
                    .equals(status)) {
                result.add(task);
            }
        }
        return result;
    }

    @Override
    public List<Task> findByTag(String tag) {
        List<Task> result = new ArrayList<>();
        for (Task task : tasks) {
            if (task.getTags()
                    .contains(tag)) {
                result.add(task);
            }
        }
        return result;
    }
}
