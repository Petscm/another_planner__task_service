package petscm.another_planner.task_service.model.restdto;

import jakarta.validation.constraints.NotBlank;

public record UsersCreateRequest(
        @NotBlank String username,
        @NotBlank String email
) { }
