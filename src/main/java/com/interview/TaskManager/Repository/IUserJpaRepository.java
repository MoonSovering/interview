package com.interview.TaskManager.Repository;

import com.interview.TaskManager.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IUserJpaRepository extends JpaRepository<User, Long> {
}
