package petscm.another_planner.task_service.model.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;

@Entity
@Table(name = "tasks")
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
public class Task {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id private Long id;
    @NotNull private String title;
    @Column(length = 1024)
    private String description;
    @NotNull private boolean completed = false;
    private Instant deadline;
    @CreationTimestamp private Instant createdAt;
    @UpdateTimestamp private Instant updatedAt;
    @NotNull private String timezone;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}