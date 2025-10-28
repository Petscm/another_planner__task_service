package petscm.another_planner.task_service.model.restdto;

import java.time.ZonedDateTime;

public record TasksPatchRequest(
        String title,
        String description,
        Boolean completed,
        ZonedDateTime deadline
) {}
