package petscm.another_planner.task_service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import petscm.another_planner.task_service.model.mapper.TaskMapper;
import petscm.another_planner.task_service.model.restdto.TasksCreateRequest;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@SpringBootTest
public class TaskMapperTests {
    @Autowired
    private TaskMapper taskMapper;

    @Test
    public void Given_SomeCorrectTasksCreateRequest_When_CallingMapperToTask_Then_ReturnsCorrectTask() {
        final var now = Instant.now();
        var request = new TasksCreateRequest(
                "*",
                null,
                ZonedDateTime.of(LocalDateTime.ofInstant(now, ZoneId.of("UTC")).plusHours(4), ZoneId.of("Europe/Moscow")),
                "Europe/Moscow",
                1L
        );
        var task = taskMapper.toTask(request);

        assertThat(task.getTitle()).isEqualTo("*");
        assertThat(task.getDeadline()).isEqualTo(now.plus(4, ChronoUnit.HOURS));
        assertThat(task.getTimezone()).isEqualTo("Europe/Moscow");
    }

//    @Test
//    public void Given_NotCorrectTasksCreateRequest_When_CallingMapperToTask_Then_ReturnsTaskWithDefaultValues() {
//        var request = new TasksCreateRequest(
//                "",
//                null,
//                ZonedDateTime.of(LocalDateTime.ofInstant(Instant.now(), ZoneId.of("UTC")).plusHours(4), ZoneId.of("Europe/Moscow"))
//        );
//        var task = taskMapper.toTask(request);
//
//        assertThat(task.getTitle()).isEqualTo("*");
//        assertThat(task.getDeadline()).isEqualTo(Instant.now().plus(4, ChronoUnit.HOURS));
//        assertThat(task.getTimezone()).isEqualTo("Europe/Moscow");
//    }
}