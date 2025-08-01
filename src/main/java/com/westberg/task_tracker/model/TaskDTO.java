package com.westberg.task_tracker.model;

import com.westberg.task_tracker.utilities.TaskStatus;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class TaskDTO {
    private String newDesc;
    private TaskStatus newStatus;
}
