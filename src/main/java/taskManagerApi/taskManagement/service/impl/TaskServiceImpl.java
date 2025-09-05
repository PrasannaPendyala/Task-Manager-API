package taskManagerApi.taskManagement.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import taskManagerApi.taskManagement.dto.TaskRequest;
import taskManagerApi.taskManagement.dto.TaskResponse;
import taskManagerApi.taskManagement.entity.Task;
import taskManagerApi.taskManagement.enums.Priority;
import taskManagerApi.taskManagement.enums.TaskStatus;
import taskManagerApi.taskManagement.exception.ResourceNotFoundException;
import taskManagerApi.taskManagement.mapper.TaskMapper;
import taskManagerApi.taskManagement.repository.TaskRepository;
import taskManagerApi.taskManagement.service.TaskService;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;

    @Override
    public TaskResponse create(TaskRequest request) {
        Task entity = TaskMapper.toEntity(request);
        return TaskMapper.toResponse(taskRepository.save(entity));
    }

    @Override
    public TaskResponse getById(Long id) {
        Task t = taskRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("task " + id + " not found"));
        return TaskMapper.toResponse(t);
    }

    @Override
    public Page<TaskResponse> list(TaskStatus status, Priority priority, String q, Pageable pageable) {
        Page<Task> page;

        if(status != null) {
            page = taskRepository.findByStatus(status, pageable);
        } else if (priority != null) {
            page = taskRepository.findByPriority(priority, pageable);
        } else if (q != null && !q.isBlank()) {
            page = taskRepository.findByTitleContainingIgnoreCase(q.trim(), pageable);
        }
        else {
            page = taskRepository.findAll(pageable);
        }
        return page.map(TaskMapper::toResponse);
    }

    @Override
    public TaskResponse update(Long id, TaskRequest request) {
        Task existing = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task " + id + " not found"));
        TaskMapper.updatedEntity(existing, request);
        return TaskMapper.toResponse(taskRepository.save(existing));
    }

    @Override
    public void delete(Long id) {
        if(!taskRepository.existsById(id)) throw new ResourceNotFoundException("Task " + id + " not found");
        taskRepository.deleteById(id);
    }
}
