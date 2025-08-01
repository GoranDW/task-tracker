package com.westberg.task_tracker.controller;

import com.westberg.task_tracker.model.TaskDTO;
import com.westberg.task_tracker.model.Task;
import com.westberg.task_tracker.service.TaskService;
import com.westberg.task_tracker.utilities.TaskStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    TaskService taskService;

    @GetMapping
    public List<Task> getAllTasks() {
        return taskService.listTasks();
    }

    @GetMapping("/{id}")
    public Task getTask(@PathVariable int id) {
        return taskService.lookUpTask(id);
    }

    @PostMapping
    public Task createTask(@RequestBody TaskDTO info) {
        return taskService.addTask(info.getNewDesc(), info.getNewStatus());
    }

    @PutMapping("/{id}")
    public Task editTask(@PathVariable int id,
                         @RequestBody TaskDTO info) {
        return taskService.editTask(id, info.getNewDesc(), info.getNewStatus());
    }

    @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable int id) {
        return taskService.deleteTask(id);
    }

}
