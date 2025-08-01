package com.westberg.task_tracker.service;

import com.westberg.task_tracker.utilities.TaskStatus;
import com.westberg.task_tracker.model.Task;

import java.util.List;

public interface ITaskService  {
    public List<Task> listTasks();

    public Task lookUpTask(int taskId);

    public Task addTask(String description, TaskStatus status);

    public Task editTask(int taskId, String newDesc, TaskStatus newStatus);

    public String deleteTask(int taskId);
}
