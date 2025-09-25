package com.example.taskservice.service;

import com.example.taskservice.dto.TaskDto;
import com.example.taskservice.dto.TaskWithUserDto;
import com.example.taskservice.mapper.TaskMapper;
import com.example.taskservice.repo.TaskRepository;
import com.example.taskservice.entity.Task;
import com.example.taskservice.client.UserFeignClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {
    private final TaskRepository taskRepository;
    private final TaskMapper taskMapper;
    private final UserFeignClient userClient;

    public List<TaskDto> getTasks(){
        return taskMapper.toDtoList(taskRepository.findAll());
    }

    public TaskDto getTask(Long id){
        return taskRepository.findById(id).map(taskMapper::toDto).orElse(null);
    }

    public TaskDto addTask(TaskDto dto){
        userClient.getUserById(dto.getAuthorId());
        Task task = taskMapper.toEntity(dto);
        return taskMapper.toDto(taskRepository.save(task));
    }

    public TaskDto updateTask(TaskDto dto){
        return taskMapper.toDto(taskRepository.save(taskMapper.toEntity(dto)));
    }

    public void deleteTask(Long id){
        taskRepository.findById(id).ifPresent(taskRepository::delete);
    }



    public List<TaskWithUserDto> getAllTasksWithUsers() {
        return taskRepository.findAll()
                .stream()
                .map(task -> {
                    TaskWithUserDto dto = new TaskWithUserDto();
                    dto.setId(task.getId());
                    dto.setTitle(task.getTitle());
                    dto.setDescription(task.getDescription());
                    dto.setDueDate(task.getDueDate());
                    dto.setStatus(task.getStatus());
                    dto.setAuthorId(task.getAuthorId());

                    Object user = userClient.getUserById(task.getAuthorId());
                    dto.setAuthor(user);

                    return dto;
                })
                .toList();
    }


}
