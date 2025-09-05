package taskManagerApi.taskManagement.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import taskManagerApi.taskManagement.enums.Priority;
import taskManagerApi.taskManagement.enums.TaskStatus;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TaskRequest {

    @NotNull(message = "title is required")
    @Size(max = 120)
    private String title;

    @Size(max = 1000)
    private  String description;

    @Builder.Default
    private TaskStatus status = TaskStatus.PENDING;

    @Builder.Default
    private Priority priority = Priority.MEDIUM;

    private LocalDate dueDate;

}
