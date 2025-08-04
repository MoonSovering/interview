package com.interview.TaskManager.Repository;

import com.interview.TaskManager.Model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ITaskJpaRepository extends JpaRepository<Task, Long> {
}
