package org.springbootjpa.taskmanagement.service;

import org.springbootjpa.taskmanagement.entity.Tasks;
import org.springbootjpa.taskmanagement.repository.TaskRepository;
import org.springframework.scheduling.config.Task;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository){
        this.taskRepository = taskRepository;
    }

    public Tasks createTask(Tasks task){
        return taskRepository.save(task);
    }

    public List<Tasks> findAll(){
        return taskRepository.findAll();
    }

    public Tasks findById(int id){
        return taskRepository.findById(id).orElse(null);
    }

    public String deleteById(int id){
        taskRepository.deleteById(id);
        return "Task deleted successfully";
    }
}
