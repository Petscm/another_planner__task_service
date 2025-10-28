package petscm.another_planner.task_service.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.*;
import java.time.temporal.TemporalAdjusters;
import java.util.Collection;

@RestController
@RequestMapping("api/home")
public class HomeController {
    @GetMapping
    public ResponseEntity<String> getNow() {
        return ResponseEntity.ok(LocalDateTime.now().toString());
    }

    @GetMapping("date")
    public ResponseEntity<String> getDate() {
        return ResponseEntity.ok(LocalDate.now().toString());
    }

    @GetMapping("/foundation")
    public ResponseEntity<String> getDateOfFoundation() {
        return ResponseEntity.ok(LocalDate.of(2023, 10, 10).toString());
    }

    @GetMapping("/plus/{days}")
    public ResponseEntity<String> getNowViaPlus(@PathVariable int days) {
        return ResponseEntity.ok(LocalDateTime.now().plusDays(days).toString());
    }

    @GetMapping("/dayOfWeek")
    public ResponseEntity<String> getDayOfWeek() {
        return ResponseEntity.ok(LocalDateTime.now().getDayOfWeek().toString());
    }

    @GetMapping("/dayOfWeek/plus/{days}")
    public ResponseEntity<String> getDayOfWeek(@PathVariable int days) {
        return ResponseEntity.ok(LocalDateTime.now().plusDays(days).getDayOfWeek().toString());
    }

    @GetMapping("/dayOfMonth")
    public ResponseEntity<String> getDayOfMonth() {
        return ResponseEntity.ok(String.valueOf(LocalDateTime.now().getDayOfMonth()));
    }

    @GetMapping("/dayOfMonth/plus/{days}")
    public ResponseEntity<String> getDayOfMonth(@PathVariable int days) {
        return ResponseEntity.ok(String.valueOf(LocalDateTime.now().plusDays(days).getDayOfMonth()));
    }

    @GetMapping("compareDaysOfWeek/{daysPlus}")
    public ResponseEntity<Boolean> ext(@PathVariable int daysPlus) {
        var dayOfWeek = LocalDateTime.now().getDayOfWeek();
        return ResponseEntity.ok(dayOfWeek.compareTo(dayOfWeek.plus(daysPlus)) < 0);
    }

    @GetMapping("lastMondayInMonth")
    public ResponseEntity<String> ext() {
        var date = LocalDate.now().with(TemporalAdjusters.lastInMonth(DayOfWeek.MONDAY));
        return ResponseEntity.ok(date.toString());
    }

    @GetMapping("time")
    public ResponseEntity<String> getTime() {
        return ResponseEntity.ok(LocalTime.now().toString());
    }

    @GetMapping("zones")
    public ResponseEntity<Collection<String>> getZones() {
        return ResponseEntity.ok(ZoneId.getAvailableZoneIds());
    }

    @GetMapping("zoned")
    public ResponseEntity<String> getZoned(@RequestParam String zone) {
        return ResponseEntity.ok(ZonedDateTime.of(LocalDateTime.now(), ZoneId.of(zone)).toString());
    }

    @GetMapping("between/days/{date}")
    public ResponseEntity<String> getZonedPlus(@PathVariable ZonedDateTime date) {
        return ResponseEntity.ok(String.valueOf(
                Period.between(
                        LocalDate.now(),
                        date.toLocalDate()
                ).getDays())
        );
    }
}