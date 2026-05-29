package com.learning.ToDo.models;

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
//    @Size(min=3,max=100)
//    @Min(value = 3)
//    @Max(value = 100)
    @NotNull
    String title;
    @NotBlank
    @NotNull
    String description;
    Boolean isCompleted;
//    @Email
//    String email;
//    @Pattern(regexp = "^[0-9]{10}$")
//    int phone;

}
