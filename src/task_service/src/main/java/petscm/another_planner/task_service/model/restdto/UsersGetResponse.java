package petscm.another_planner.task_service.model.restdto;

public record UsersGetResponse(
        Long id,
        String username,
        String email
) {}