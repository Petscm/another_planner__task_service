package petscm.another_planner.task_service.controller;

import petscm.another_planner.task_service.model.restdto.UsersCreateRequest;
import petscm.another_planner.task_service.model.restdto.UsersCreateResponse;
import petscm.another_planner.task_service.model.restdto.UsersGetResponse;
import petscm.another_planner.task_service.model.restdto.common.TasksCommonResponse;
import petscm.another_planner.task_service.service.UsersService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("api/users")
@RequiredArgsConstructor
public class UserController {
    private final UsersService usersService;

    @GetMapping
    public ResponseEntity<Collection<UsersGetResponse>> getAllUsers() {
        return ResponseEntity.ok(usersService.getAllUsers());
    }

    @PostMapping
    public ResponseEntity<UsersCreateResponse> createUser(@RequestBody @Valid UsersCreateRequest request) {
          return ResponseEntity.ok(usersService.createUser(request));
    }

    @GetMapping("/{id}/tasks")
    public ResponseEntity<Collection<TasksCommonResponse>> getUserTasks(@PathVariable Long id) {
        return ResponseEntity.ok(usersService.getUserTasks(id));
    }

}