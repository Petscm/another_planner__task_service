package petscm.another_planner.task_service.service;

import petscm.another_planner.task_service.model.mapper.TaskMapper;
import petscm.another_planner.task_service.model.mapper.UserMapper;
import petscm.another_planner.task_service.model.restdto.UsersCreateRequest;
import petscm.another_planner.task_service.model.restdto.UsersCreateResponse;
import petscm.another_planner.task_service.model.restdto.UsersGetResponse;
import petscm.another_planner.task_service.model.restdto.common.TasksCommonResponse;
import petscm.another_planner.task_service.repository.TaskRepository;
import petscm.another_planner.task_service.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collection;

@Service
@RequiredArgsConstructor
public class UsersService {
    private final UserRepository userRepository;
    private final TaskRepository taskRepository;
    private final UserMapper userMapper;
    private final TaskMapper taskMapper;

    @Transactional
    public Collection<TasksCommonResponse> getUserTasks(Long id) {
        return taskMapper.toListOfTasksCommonResponse(taskRepository.findByUserId(id));
    }

    @Transactional
    public Collection<UsersGetResponse> getAllUsers() {
        return userMapper.toListOfUsersGetResponse(userRepository.findAll());
    }

    @Transactional
    public UsersCreateResponse createUser(UsersCreateRequest request) {
        var user = userRepository.save(userMapper.toUser(request));
        return userMapper.toUsersCreateResponse(user);
    }
}