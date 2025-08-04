package com.interview.TaskManager.Model;

import com.interview.TaskManager.Enum.State;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "tasks")
@Getter
@Setter
@NoArgsConstructor
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private long id;

    private String title;
    private String description;

    private LocalDate limitDate;

    @Enumerated(EnumType.STRING)
    private State state = State.PENDING;

    private LocalDateTime CreationDate = LocalDateTime.now();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    public Task(long id, String title, String description, LocalDate limitDate, State state, User user) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.limitDate = limitDate;
        this.state = state;
        this.user = user;
    }

    public Task(long id, String title, String description, LocalDate limitDate, State state) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.limitDate = limitDate;
        this.state = state;
    }
}