package petscm.another_planner.task_service.model.restdto;

import java.time.ZonedDateTime;

public record TasksGetResponse(
        Long id,
        String title,
        String description,
        boolean completed,
        ZonedDateTime deadline,
        ZonedDateTime createdAt,
        ZonedDateTime updatedAt,
        Long userId
)
{ }
