package com.example.taskservice.dto;

import lombok.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaskWithUserDto {
    private Long id;
    private String title;
    private String description;
    private LocalDate dueDate;
    private String status;
    private Long authorId;
    private Object author;
}
