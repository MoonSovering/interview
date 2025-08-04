package com.interview.TaskManager.Repository;

import com.interview.TaskManager.Enum.TaskState;
import com.interview.TaskManager.Model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface ITaskJpaRepository extends JpaRepository<Task, Long> {
    @Query("SELECT t FROM Task t WHERE t.user.userId = :userId")
    List<Task> findByUserId(@Param("userId") Long userId);

    @Query(value = """
    SELECT * FROM tasks t 
    WHERE (:state IS NULL OR t.state = :state)
    ORDER BY t.creation_date DESC
    """, nativeQuery = true)
    List<Task> findAllTasksWithState(@Param("state") String state);

    @Query(value = """
    SELECT * FROM tasks t 
    WHERE (:state IS NULL OR t.state = :state)
    AND t.user_id = :userId
    ORDER BY t.creation_date DESC
    """, nativeQuery = true)
    List<Task> findTasksByUserWithState(
            @Param("state") String state,
            @Param("userId") Long userId
    );
}
