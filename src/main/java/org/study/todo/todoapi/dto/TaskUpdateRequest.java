package org.study.todo.todoapi.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TaskUpdateRequest {
    private String description;
    private String title;
    private Boolean completed;

    public TaskUpdateRequest(){
        description = null;
        title = null;
        completed = null;
    }
}
