package org.study.todo.todoapi.service;
import org.study.todo.todoapi.model.Task;
import java.util.List;
import java.util.Optional;

public interface TaskService {
    Task createTask(String title, String description);
    List<Task> getAllTasks(Boolean completedFilter);
    Optional<Task> getTaskById(Long id);
    Task updateTask(Long id, String title, String description, Boolean completed);
    void deleteTaskById(Long id);
}
