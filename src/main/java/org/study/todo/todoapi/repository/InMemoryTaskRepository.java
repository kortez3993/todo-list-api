package org.study.todo.todoapi.repository;

import org.springframework.stereotype.Repository;
import org.study.todo.todoapi.model.Task;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
public class InMemoryTaskRepository implements TaskRepository{
    ConcurrentHashMap<Long, Task> tasks = new ConcurrentHashMap<>(); //Ключ — id задачи, значение — объект Task
    AtomicLong nextId = new AtomicLong(1L);



    @Override
    public List<Task> findAll() {
        ArrayList<Task> arrayTasks = new ArrayList<>(tasks.values());
        return arrayTasks;
    }

    @Override
    public Optional<Task> findById(Long id) {
        return Optional.ofNullable(tasks.get(id));
    }

    @Override
    public Task save(Task task) {
        if (task.getId() == null){ // новая задача
            long newId = nextId.getAndIncrement();
            task.setId(newId);
            tasks.put(newId, task);
            return task;
        } else { // задача уже есть
            tasks.put(task.getId(), task);
            return task;
        }
    }

    @Override
    public void deleteById(Long id) {
        tasks.remove(id);
    }

    @Override
    public List<Task> findByCompleted(boolean completed) {
        return tasks.values().stream().filter(task -> task.isCompleted() == completed).collect(Collectors.toList()); //Stream API для фильтрации
    }
}
