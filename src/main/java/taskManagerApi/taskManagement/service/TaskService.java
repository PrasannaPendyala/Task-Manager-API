package taskManagerApi.taskManagement.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import taskManagerApi.taskManagement.dto.TaskRequest;
import taskManagerApi.taskManagement.dto.TaskResponse;
import taskManagerApi.taskManagement.enums.Priority;
import taskManagerApi.taskManagement.enums.TaskStatus;

public interface TaskService {

    TaskResponse create(TaskRequest request);

    TaskResponse getById(Long id);

    Page<TaskResponse> list(TaskStatus status, Priority priority, String q, Pageable pageable);

    TaskResponse update(Long id, TaskRequest request);

    void delete(Long id);
}
