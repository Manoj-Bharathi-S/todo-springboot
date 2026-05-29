package com.learning.ToDo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jdk.jfr.DataAmount;
import lombok.Data;

@Entity
@Table(name = "todo")
@Data
public class ToDo {
    @Id
    @GeneratedValue
    long id;
    String title;
    String description;
    Boolean isCompleted;

}
