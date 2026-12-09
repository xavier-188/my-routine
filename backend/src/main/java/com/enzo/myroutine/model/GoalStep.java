package com.enzo.myroutine.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "goal_steps")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GoalStep {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "goal_id", nullable = false)
    private User user;

    @Column
    private String title;

    @Column
    private boolean completed;

}
