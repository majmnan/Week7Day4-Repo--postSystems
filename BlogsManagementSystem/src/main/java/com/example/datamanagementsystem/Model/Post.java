package com.example.datamanagementsystem.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "Title must not be empty")
    @Size(min = 8, max = 40, message = "Title must be between 8 and 40 characters")
    @Column(columnDefinition = "varchar(40) not null")
    private String title;

    @NotEmpty(message = "Content must not be empty")
    @Size(min = 20, message = "Content must be at least 20 characters long")
    @Column(columnDefinition = "varchar(250)")
    private String content;

    @NotNull(message = "Category ID is required")
    @Column(columnDefinition = "int not null")
    private Integer categoryId;

    @NotNull(message = "User ID is required")
    @Column(columnDefinition = "int not null")
    private Integer userId;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Column(columnDefinition = "date")
    private LocalDate publishDate;


}
