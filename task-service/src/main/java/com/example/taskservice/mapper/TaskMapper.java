package com.example.taskservice.mapper;

import com.example.taskservice.dto.TaskDto;
import com.example.taskservice.entity.Task;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TaskMapper {
    TaskDto toDto(Task task);
    Task toEntity(TaskDto dto);
    List<TaskDto> toDtoList(List<Task> tasks);
}
