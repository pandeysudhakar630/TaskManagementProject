package org.springbootjpa.taskmanagement.controller;


import org.springbootjpa.taskmanagement.entity.Tasks;
import org.springbootjpa.taskmanagement.service.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService){
        this.taskService = taskService;
    }

    @PostMapping
    public Tasks createTask(@RequestBody Tasks task){
        return taskService.createTask(task);
    }

    @GetMapping
    public List<Tasks> getTasks(){
        return taskService.findAll();
    }

    @GetMapping("/{id}")
    public Tasks getTaskById(@PathVariable int id){
        return taskService.findById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable int id){
        taskService.deleteById(id);
        return "Task deleted successfully";
    }
}
