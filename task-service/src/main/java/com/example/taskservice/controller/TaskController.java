package com.example.taskservice.controller;

import com.example.taskservice.dto.TaskDto;
import com.example.taskservice.dto.TaskWithUserDto;
import com.example.taskservice.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/task")
public class TaskController {
    private final TaskService taskService;



    @GetMapping("/with-users")
    public ResponseEntity<List<TaskWithUserDto>> getAllTasksWithUsers() {
        return ResponseEntity.ok(taskService.getAllTasksWithUsers());
    }


    @GetMapping
    public List<TaskDto> list(){
        return taskService.getTasks();
    }

    @GetMapping("/{id}")
    public TaskDto get(@PathVariable Long id){
        return taskService.getTask(id);
    }

    @PostMapping
    public ResponseEntity<TaskDto> create(@RequestBody TaskDto dto){
        return ResponseEntity.ok(taskService.addTask(dto));
    }

    @PutMapping
    public TaskDto update(@RequestBody TaskDto dto){
        return taskService.updateTask(dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        taskService.deleteTask(id);
    }
}
