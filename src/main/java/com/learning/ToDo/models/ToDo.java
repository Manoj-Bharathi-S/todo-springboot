package com.learning.ToDo.models;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.*;
import jdk.jfr.DataAmount;
import lombok.Data;
import org.springframework.web.bind.annotation.PathVariable;

@Entity
@Table(name = "todo")
@Data
public class ToDo {
    @Id
    @GeneratedValue
    long id;
    @NotBlank
    @NotNull
    @Schema(name = "title",example = "Your task")
    String title;
    @NotBlank
    @NotNull
    String description;
    Boolean isCompleted;


}
