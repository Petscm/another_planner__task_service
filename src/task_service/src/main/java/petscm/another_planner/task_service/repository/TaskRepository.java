package petscm.another_planner.task_service.repository;

import petscm.another_planner.task_service.model.entities.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    Collection<Task> findByUserId(Long userId);
}