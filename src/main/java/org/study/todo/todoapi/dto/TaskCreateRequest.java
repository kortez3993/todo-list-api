package org.study.todo.todoapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TaskCreateRequest {
    @NotBlank
    @Size(max=100)
    private String title;
    private String description;

    public TaskCreateRequest(){
        title = null;
        description = null;
    }
}
