package com.example.datamanagementsystem.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Comment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "Content must not be null")
    @Size(min = 4, max = 100, message = "Content must be between 4 and 100 characters")
    @Column(columnDefinition = "varchar(100) not null")
    private String content;

    @NotNull(message = "User ID is required")
    @Column(columnDefinition = "int not null")
    private Integer userId;

    @NotNull(message = "Post ID is required")
    @Column(columnDefinition = "int not null")
    private Integer postId;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Column(columnDefinition = "date")
    private LocalDate commentDate;
}
