package taskManagerApi.taskManagement.mapper;

import taskManagerApi.taskManagement.dto.TaskRequest;
import taskManagerApi.taskManagement.dto.TaskResponse;
import taskManagerApi.taskManagement.entity.Task;

import java.time.LocalDateTime;

public class TaskMapper {

    public static Task toEntity(TaskRequest request) {
        return Task.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .status(request.getStatus())
                .priority(request.getPriority())
                .dueDate(request.getDueDate())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
    }

    public static void updatedEntity(Task entity, TaskRequest request) {
        if(request.getTitle() != null) entity.setTitle(request.getTitle());
        if(request.getDescription() != null) entity.setDescription((request.getDescription()));
        if(request.getStatus() != null) entity.setStatus(request.getStatus());
        if(request.getPriority() != null) entity.setPriority(request.getPriority());
        if(request.getDueDate() != null) entity.setDueDate(request.getDueDate());
        entity.setUpdatedAt(LocalDateTime.now());

    }

    public static TaskResponse toResponse(Task t) {
        return TaskResponse.builder()
                .id(t.getId())
                .title(t.getTitle())
                .description(t.getDescription())
                .status(t.getStatus())
                .priority(t.getPriority())
                .dueDate(t.getDueDate())
                .createdAt(t.getCreatedAt())
                .updatedAt(t.getUpdatedAt())
                .build();
    }
}
