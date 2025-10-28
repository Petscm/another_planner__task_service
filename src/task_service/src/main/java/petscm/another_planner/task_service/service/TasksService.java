package petscm.another_planner.task_service.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import petscm.another_planner.task_service.model.mapper.TaskMapper;
import petscm.another_planner.task_service.model.restdto.TasksCreateRequest;
import petscm.another_planner.task_service.model.restdto.TasksUpdateRequest;
import petscm.another_planner.task_service.model.restdto.common.TasksCommonResponse;
import petscm.another_planner.task_service.repository.TaskRepository;
import petscm.another_planner.task_service.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class TasksService {
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final TaskMapper taskMapper;
    private final ObjectMapper objectMapper;

    public TasksCommonResponse createTask(TasksCreateRequest request) {
        var task = taskMapper.toTask(request);
        var user = userRepository.findById(request.userId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        task.setUser(user);
        taskRepository.save(task);
        return taskMapper.toTasksCommonResponse(task);
    }

    public Collection<TasksCommonResponse> getAllTasks() {
        return taskMapper.toListOfTasksCommonResponse(taskRepository.findAll());
    }

    @Transactional
    public TasksCommonResponse patchTask(Long id, Map<String, Object> patchOpt) throws JsonProcessingException {
        var task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));
        var updatedTask = objectMapper.updateValue(task, patchOpt);

        return taskMapper.toTasksCommonResponse(taskRepository.save(updatedTask));
    }

    @Transactional
    public TasksCommonResponse updateTask(Long id, TasksUpdateRequest request) {
        var task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));
        var updatedTask = taskMapper.toTask(request);
        task.setTitle(updatedTask.getTitle());
        task.setDescription(updatedTask.getDescription());
        task.setCompleted(updatedTask.isCompleted());
        task.setDeadline(updatedTask.getDeadline());
        task.setTimezone(updatedTask.getTimezone());

        return taskMapper.toTasksCommonResponse(taskRepository.save(task));
    }
}