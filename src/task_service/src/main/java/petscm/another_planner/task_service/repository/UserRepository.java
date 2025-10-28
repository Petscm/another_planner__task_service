package petscm.another_planner.task_service.repository;

import petscm.another_planner.task_service.model.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository  extends JpaRepository<User, Long> {
}
