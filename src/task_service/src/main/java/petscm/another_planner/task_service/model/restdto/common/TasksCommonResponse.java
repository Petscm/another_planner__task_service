package petscm.another_planner.task_service.model.restdto.common;

import java.time.ZonedDateTime;

public record TasksCommonResponse(
        Long id,
        String title,
        String description,
        boolean completed,
        ZonedDateTime createdAt,
        ZonedDateTime updatedAt,
        ZonedDateTime deadline,
        Long userId
) {}

