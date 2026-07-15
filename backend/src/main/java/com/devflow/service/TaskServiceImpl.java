package com.devflow.service;

import com.devflow.model.Category;
import com.devflow.model.Status;
import com.devflow.model.Task;
import com.devflow.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class TaskServiceImpl implements TaskService {
    private final TaskRepository taskRepository;
    private Long nextId = 1L;

    public TaskServiceImpl(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public Task createTask(Task task) {
        task.setId(nextId++);
        return taskRepository.save(task);

    }

    @Override
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    @Override
    public Task getTaskById(Long id) {
        return taskRepository.findById(id);
    }

    @Override
    public Task updateTask(Long id, Task updatedTask) {

        Task existingTask = getTaskById(id);

        if (existingTask != null) {

            existingTask.setTitle(updatedTask.getTitle());
            existingTask.setDescription(updatedTask.getDescription());
            existingTask.setCategory(updatedTask.getCategory());
            existingTask.setPriority(updatedTask.getPriority());
            existingTask.setStatus(updatedTask.getStatus());
            existingTask.setDueDate(updatedTask.getDueDate());
            existingTask.setTags(updatedTask.getTags());
            existingTask.setUpdatedAt(LocalDateTime.now());

            return existingTask;
        }

        return null;
    }

    @Override
    public boolean deleteTask(Long id) {
        return taskRepository.deleteById(id);
    }

    @Override
    public List<Task> searchByTitle(String keyword) {
        return taskRepository.searchByTitle(keyword);
    }

    @Override
    public List<Task> getTasksByCategory(Category category) {
        return taskRepository.findByCategory(category);
    }

    @Override
    public List<Task> getTasksByStatus(Status status) {
        return taskRepository.findByStatus(status);
    }

    @Override
    public List<Task> getTasksByTag(String tag) {
        return taskRepository.findByTag(tag);
    }

    @Override
    public List<Task> sortByPriority() {
        List<Task> sortedTasks = new ArrayList<>(taskRepository.findAll());
        Collections.sort(sortedTasks, new Comparator<Task>() {
            @Override
            public int compare(Task task1, Task task2) {
                return task2.getPriority().compareTo(task1.getPriority());
            }
        });
        return sortedTasks;
    }

    @Override
    public List<Task> sortByDueDate() {
        List<Task> sortedTasks = new ArrayList<>(taskRepository.findAll());
        Collections.sort(sortedTasks, new Comparator<Task>() {
            @Override
            public int compare(Task task1, Task task2) {
                return task2.getDueDate().compareTo(task1.getDueDate());
            }
        });
        return sortedTasks;
    }

    @Override
    public List<Task> sortByCreatedDate() {
        List<Task> sortedTasks = new ArrayList<>(taskRepository.findAll());
        Collections.sort(sortedTasks, new Comparator<Task>() {
            @Override
            public int compare(Task task1, Task task2) {
                return task2.getCreatedAt().compareTo(task1.getCreatedAt());
            }
        });
        return sortedTasks;
    }

    @Override
    public int getTotalTasks() {
        return taskRepository.findAll().size();
    }

    @Override
    public int getCompletedTasksCount() {
        int count = 0;
        List<Task> tasks = taskRepository.findAll();
        for (Task task : tasks) {
            if (task.getStatus() == Status.COMPLETED) {
                count++;
            }
        }
        return count;
    }

    @Override
    public int getPendingTasksCount() {
        int count = 0;
        List<Task> tasks = taskRepository.findAll();
        for (Task task : tasks) {
            if (task.getStatus() == Status.TODO) {
                count++;
            }
        }
        return count;
    }

    @Override
    public int getInProgressTasksCount() {
        int count = 0;
        List<Task> tasks = taskRepository.findAll();
        for (Task task : tasks) {
            if (task.getStatus() == Status.IN_PROGRESS) {
                count++;
            }
        }
        return count;
    }

    @Override
    public int getCancelledTasksCount() {
        int count = 0;
        List<Task> tasks = taskRepository.findAll();
        for (Task task : tasks) {
            if (task.getStatus() == Status.CANCELLED) {
                count++;
            }
        }
        return count;
    }

    @Override
    public Map<Category, Integer> getTaskCountByCategory() {

        Map<Category, Integer> categoryCount =
                new HashMap<Category, Integer>();

        List<Task> tasks = taskRepository.findAll();

        for (Task task : tasks) {

            Category category = task.getCategory();

            if (categoryCount.containsKey(category)) {

                categoryCount.put(
                        category,
                        categoryCount.get(category) + 1
                );

            } else {

                categoryCount.put(category, 1);

            }

        }

        return categoryCount;
    }

    @Override
    public Task updateTaskStatus(Long id, Status status) {
        Task task = getTaskById(id);
        if (task!=null){
            task.setStatus(status);
            task.setUpdatedAt(LocalDateTime.now());
            return task;
        }
        return null;
    }

    @Override
    public List<Task> getOverdueTasks() {
        List<Task> overdueTasks = new ArrayList<>();
        List<Task> tasks = taskRepository.findAll();
        for (Task task : tasks){
            if(task.getDueDate().isBefore(LocalDateTime.now())
            &&task.getStatus()!=Status.COMPLETED
            &&task.getStatus()!=Status.CANCELLED){
                overdueTasks.add(task);
            }
        }
        return overdueTasks;
    }

    @Override
    public String getDashboardSummary() {

        StringBuilder dashboard = new StringBuilder();

        dashboard.append("\n==============================\n");
        dashboard.append("      DEVFLOW DASHBOARD\n");
        dashboard.append("==============================\n\n");

        dashboard.append("TASK SUMMARY\n");
        dashboard.append("--------------------------------\n");

        dashboard.append("Total Tasks       : ")
                .append(getTotalTasks())
                .append("\n");

        dashboard.append("Completed Tasks   : ")
                .append(getCompletedTasksCount())
                .append("\n");

        dashboard.append("Pending Tasks     : ")
                .append(getPendingTasksCount())
                .append("\n");

        dashboard.append("In Progress Tasks : ")
                .append(getInProgressTasksCount())
                .append("\n");

        dashboard.append("Cancelled Tasks   : ")
                .append(getCancelledTasksCount())
                .append("\n\n");

        dashboard.append("Overdue Tasks     : ")
                .append(getOverdueTasks().size())
                .append("\n\n");

        dashboard.append("CATEGORY BREAKDOWN\n");
        dashboard.append("--------------------------------\n");

        Map<Category, Integer> categoryStats =
                getTaskCountByCategory();

        for (Map.Entry<Category, Integer> entry : categoryStats.entrySet()) {

            dashboard.append(entry.getKey())
                    .append(" : ")
                    .append(entry.getValue())
                    .append("\n");
        }

        return dashboard.toString();
    }
}
