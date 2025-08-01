package com.westberg.task_tracker.service;

import com.westberg.task_tracker.utilities.TaskException;
import com.westberg.task_tracker.utilities.TaskStatus;
import com.westberg.task_tracker.model.Task;
import com.westberg.task_tracker.repository.ITaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TaskService implements ITaskService {

    @Autowired
    private ITaskRepository taskRepo;


    @Override
    public List<Task> listTasks() {
        return taskRepo.findAll();
    }

    public Task lookUpTask(int taskId) {
        return taskRepo.findById(taskId).orElse(null);
    }

    @Override
    public Task addTask(String description, TaskStatus status) {
        if (description.isBlank() || status == null) {
            throw new TaskException("Both description and status must be complete.");
        }

        Task newTask = new Task();
        newTask.setDescription(description);
        newTask.setStatus(status);

        taskRepo.save(newTask);
        return newTask;
    }


    @Override
    public Task editTask(int taskId, String newDesc, TaskStatus newStatus) {
        if (newDesc.isBlank() && newStatus == null) {
            throw new TaskException("At least one of the modifiable fields must be complete and valid.");
        }

        Task toEdit = this.lookUpTask(taskId);
        if (toEdit == null) {
            throw new TaskException("Task not found.");
        }

        toEdit.setDescription(newDesc);
        toEdit.setStatus(newStatus);

        taskRepo.save(toEdit);
        return toEdit;
    }

    @Override
    public String deleteTask(int taskId) {
        Task toDelete = this.lookUpTask(taskId);
        if (toDelete == null) {
            throw new TaskException("Task not found.");
        }

        taskRepo.delete(toDelete);
        return "Task was successfully deleted";
    }
}
