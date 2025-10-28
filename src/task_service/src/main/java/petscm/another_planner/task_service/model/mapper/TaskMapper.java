package petscm.another_planner.task_service.model.mapper;

import petscm.another_planner.task_service.model.entities.Task;
import petscm.another_planner.task_service.model.restdto.TasksCreateRequest;
import petscm.another_planner.task_service.model.restdto.TasksUpdateRequest;
import petscm.another_planner.task_service.model.restdto.common.TasksCommonResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.Collection;
import java.util.List;

@Component
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        imports =  {TaskMapper.TimezoneMapper.class})
public interface TaskMapper {
    
//    @Mapping(source = "deadline", target = "deadline", qualifiedByName = "mapToInstant")
    @Mapping(source = "deadline", target = "deadline", qualifiedByName = "mapToInstant")
    @Mapping(target = "user", ignore = true)
    Task toTask(TasksCreateRequest request);

    @Mapping(target = "deadline", expression = "java(TaskMapper.TimezoneMapper.applyTimezone(task.getDeadline(), task.getTimezone()))")
    @Mapping(target = "createdAt", expression = "java(TaskMapper.TimezoneMapper.applyTimezone(task.getCreatedAt(), task.getTimezone()))")
    @Mapping(target = "updatedAt", expression = "java(TaskMapper.TimezoneMapper.applyTimezone(task.getUpdatedAt(), task.getTimezone()))")
    @Mapping(target = "userId", expression = "java(task.getUser().getId())")
    TasksCommonResponse toTasksCommonResponse(Task task);
    List<TasksCommonResponse> toListOfTasksCommonResponse(Collection<Task> tasks);

    @Mapping(source = "deadline", target = "deadline", qualifiedByName = "mapToInstant")
    Task toTask(TasksUpdateRequest request);

    @Named("mapToInstant")
    default Instant mapToInstant(ZonedDateTime zonedDateTime) {
        if (zonedDateTime == null) {
            return null;
        }
        return zonedDateTime.toLocalDateTime().toInstant(ZoneOffset.UTC);
    }

    @Named("mapToTimezone")
    default String mapToTimezone(ZonedDateTime zonedDateTime) {
        if (zonedDateTime == null) {
            return null;
        }
        System.out.println(zonedDateTime.getZone().getId());
        return zonedDateTime.getZone().getId();
    }

    final class TimezoneMapper {
        public static ZonedDateTime applyTimezone(Instant instant, String timezone) {
            if (instant == null || timezone == null) return null;
            return instant.atZone(ZoneId.of(timezone));
        }
    }
}
