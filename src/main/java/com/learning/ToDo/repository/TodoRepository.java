package com.learning.ToDo.repository;

import com.learning.ToDo.models.ToDo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface TodoRepository extends JpaRepository<ToDo,Long> {
    // JPQL uses the Entity name (Todo) and Java properties (isCompleted)
    @Query("SELECT t FROM ToDo t WHERE t.isCompleted = true")
    List<ToDo> findAllCompleteTodos();

    @Query("SELECT t FROM ToDo t WHERE t.isCompleted = false")
    List<ToDo> findAllInCompleteTodos();
}
