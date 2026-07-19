package com.thinktube.thinktube_backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
public class QuizAttempt {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long videoId;
    private Long userId;

    private int score;
    private int total;

    @Lob //  IMPORTANT
    @Column(columnDefinition = "LONGTEXT")
    private String answersJson;

    public int getTotal() {
        return total;
    }

    public int getScore() {
        return score;
    }

    public Long getVideoId() {
        return videoId;
    }
}