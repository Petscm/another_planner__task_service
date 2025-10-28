package petscm.another_planner.task_service.model.restdto;

public record UsersCreateResponse (
        Long id,
        String username,
        String email
) {}