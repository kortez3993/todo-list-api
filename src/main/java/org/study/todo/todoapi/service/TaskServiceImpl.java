package org.study.todo.todoapi.service;
import org.springframework.stereotype.Service;
import org.study.todo.todoapi.model.Task;
import org.study.todo.todoapi.repository.TaskRepository;
import org.study.todo.todoapi.exception.TaskNotFoundException;
import java.util.List;
import java.util.Optional;

@Service
public class TaskServiceImpl implements TaskService{
    private final TaskRepository repository;

    public TaskServiceImpl(TaskRepository repository) {
        this.repository = repository;
    }

    @Override
    public Task createTask(String title, String description) {
        Task task = new Task(title, description);
        repository.save(task);
        return task;
    }

    @Override
    public List<Task> getAllTasks(Boolean completedFilter) {
        if (completedFilter == null){
            return repository.findAll();
        } else {
            return repository.findByCompleted(completedFilter);
        }
    }

    @Override
    public Optional<Task> getTaskById(Long id) {
        return repository.findById(id);
    }

    @Override
    public Task updateTask(Long id, String title, String description, Boolean completed) {
        Optional<Task> optionalTask = repository.findById(id);
        if (optionalTask.isEmpty()){
            throw new TaskNotFoundException(id);
        }
        Task task = optionalTask.get();
        if (title != null) {
            task.setTitle(title);
        }
        if (description != null) {
            task.setDescription(description);
        }
        if (completed != null) {
            task.setCompleted(completed);
        }
        repository.save(task);
        return task;
    }

    @Override
    public void deleteTaskById(Long id) {
        if (repository.findById(id).isEmpty()){
            throw new TaskNotFoundException(id);
        } else {
            repository.deleteById(id);
        }
    }
}
