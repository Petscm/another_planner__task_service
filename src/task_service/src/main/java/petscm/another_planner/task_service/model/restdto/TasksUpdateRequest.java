package petscm.another_planner.task_service.model.restdto;

import jakarta.validation.constraints.NotNull;

import java.time.ZonedDateTime;

public record TasksUpdateRequest(
        @NotNull String title,
        String description,
        boolean completed,
        ZonedDateTime deadline,
        @NotNull String timezone
) {}