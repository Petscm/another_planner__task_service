package petscm.another_planner.task_service.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import petscm.another_planner.task_service.model.mapper.TaskMapper;
import petscm.another_planner.task_service.model.restdto.TasksCreateRequest;
import petscm.another_planner.task_service.model.restdto.TasksUpdateRequest;
import petscm.another_planner.task_service.model.restdto.common.TasksCommonResponse;
import petscm.another_planner.task_service.repository.TaskRepository;
import petscm.another_planner.task_service.service.TasksService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.Map;

@RestController
@RequestMapping("api/tasks")
@RequiredArgsConstructor
public class TaskController {
    private final TaskMapper taskMapper;
    private final TaskRepository taskRepository;
    private final TasksService tasksService;

    @GetMapping
    public ResponseEntity<Collection<TasksCommonResponse>> getAllTasks() {
        return ResponseEntity.ok(tasksService.getAllTasks());
    }

    @PostMapping
    public ResponseEntity<TasksCommonResponse> createTask(@RequestBody @Valid TasksCreateRequest taskRequest) {
        var task = taskMapper.toTask(taskRequest);
        return ResponseEntity.ok(tasksService.createTask(taskRequest));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<TasksCommonResponse> patchTask(@PathVariable Long id, @RequestBody Map<String, Object> patchOpts) throws JsonProcessingException {
        return ResponseEntity.ok(tasksService.patchTask(id, patchOpts));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TasksCommonResponse> updateTask(@PathVariable Long id, @RequestBody @Valid TasksUpdateRequest request) {
        return ResponseEntity.ok(tasksService.updateTask(id, request));
    }
}
