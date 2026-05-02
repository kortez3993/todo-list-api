package org.study.todo.todoapi.repository;
import org.study.todo.todoapi.model.Task;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public interface TaskRepository {
    List<Task> findAll();
    Optional<Task> findById(Long id);
    Task save(Task task);
    void deleteById(Long id);
    List<Task> findByCompleted(boolean completed);
}
