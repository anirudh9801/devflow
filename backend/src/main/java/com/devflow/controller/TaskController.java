package com.devflow.controller;

import com.devflow.model.Category;
import com.devflow.model.Status;
import com.devflow.model.Task;
import com.devflow.service.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/tasks")
public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public List<Task> getAllTasks() {
        return taskService.getAllTasks();
    }

    @PostMapping
    public Task createTask(@RequestBody Task task) {
        return taskService.createTask(task);
    }

    @GetMapping("/{id}")
    public Task getTaskById(@PathVariable Long id) {
        return taskService.getTaskById(id);
    }

    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id, @RequestBody Task updatedTask) {
        return taskService.updateTask(id, updatedTask);
    }

    @DeleteMapping("/{id}")
    public boolean deleteTask(@PathVariable Long id) {
        return taskService.deleteTask(id);
    }

    @GetMapping("/search")
    public List<Task> searchByTitle(@RequestParam String title) {
        return taskService.searchByTitle(title);
    }

    @GetMapping("/category")
    public List<Task> getTasksByCategory(@RequestParam Category category) {
        return taskService.getTasksByCategory(category);
    }

    @GetMapping("/status")
    public List<Task> getTasksByStatus(@RequestParam Status status) {
        return taskService.getTasksByStatus(status);
    }

    @GetMapping("/tags")
    public List<Task> getTasksByTag(@RequestParam String tags){
        return taskService.getTasksByTag(tags);
    }

    @GetMapping("/sort/priority")
    public List<Task> sortByPriority(){
        return taskService.sortByPriority();
    }

    @GetMapping("/sort/due-date")
    public List<Task> sortByDueDate(){
        return taskService.sortByDueDate();
    }

    @GetMapping("/sort/created-date")
    public List<Task> sortByCreatedDate(){
        return taskService.sortByCreatedDate();
    }

    @GetMapping("/count/total")
    public int getTotalTasks(){
        return taskService.getTotalTasks();
    }

    @GetMapping("/count/completed")
    public int getCompletedTasksCount(){
        return taskService.getCompletedTasksCount();
    }

    @GetMapping("/count/pending")
    public int getPendingTasksCount(){
        return taskService.getPendingTasksCount();
    }

    @GetMapping("/count/InProgress")
    public int getInProgressTasksCount(){
        return taskService.getInProgressTasksCount();
    }

    @GetMapping("/count/cancelled")
    public int getCancelledTasksCount(){
        return taskService.getCancelledTasksCount();
    }

    @GetMapping("/count/category")
    public Map<Category,Integer> getTaskCountByCategory(){
        return taskService.getTaskCountByCategory();
    }

    @PatchMapping("/status/update/{id}")
    public Task updateTaskStatus(
            @PathVariable Long id,
            @RequestParam Status status) {

        return taskService.updateTaskStatus(id, status);
    }

    @GetMapping("/overdue")
    public List<Task> getOverdueTasks(){
        return taskService.getOverdueTasks();
    }

    @GetMapping("/dashboard")
    public String getDashboardSummary(){
        return taskService.getDashboardSummary();
    }

}
