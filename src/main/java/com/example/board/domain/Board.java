package com.example.board.domain;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Board {
    private Long id;
    private String title;
    private String author;
    private String content;
    private String password;
    private LocalDateTime createdAt;
    private int views;
}
