package petscm.another_planner.task_service.model.mapper;

import petscm.another_planner.task_service.model.entities.User;
import petscm.another_planner.task_service.model.restdto.UsersCreateRequest;
import petscm.another_planner.task_service.model.restdto.UsersCreateResponse;
import petscm.another_planner.task_service.model.restdto.UsersGetResponse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.Collection;
import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserMapper {
    User toUser(UsersCreateRequest request);
    UsersCreateResponse toUsersCreateResponse(User user);
    List<UsersCreateResponse> toAllUsersCreateResponse(Collection<User> users);
    UsersGetResponse toUsersGetResponse(User user);
    List<UsersGetResponse> toListOfUsersGetResponse(Collection<User> users);
}