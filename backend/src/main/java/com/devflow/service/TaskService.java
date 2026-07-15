package com.devflow.service;

import com.devflow.model.Category;
import com.devflow.model.Status;
import com.devflow.model.Task;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface TaskService {
    Task createTask(Task task);

    List<Task> getAllTasks();

    Task getTaskById(Long id);

    Task updateTask(Long id, Task updatedTask);

    boolean deleteTask(Long id);

    List<Task> searchByTitle(String keyword);

    List<Task> getTasksByCategory(Category category);

    List<Task> getTasksByStatus(Status status);

    List<Task> getTasksByTag(String tag);

    List<Task> sortByPriority();

    List<Task> sortByDueDate();

    List<Task> sortByCreatedDate();

    int getTotalTasks();

    int getCompletedTasksCount();

    int getPendingTasksCount();

    int getInProgressTasksCount();

    int getCancelledTasksCount();

    Map<Category,Integer> getTaskCountByCategory();

    Task updateTaskStatus(Long id , Status status);

    List<Task> getOverdueTasks();

    String getDashboardSummary();

}
