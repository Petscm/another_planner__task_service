package petscm.another_planner.task_service.model.restdto;

import jakarta.validation.constraints.NotNull;

import java.time.ZonedDateTime;

public record TasksCreateRequest(
        @NotNull String title,
        String description,
        ZonedDateTime deadline,
        @NotNull String timezone,
        @NotNull Long userId
) {}
