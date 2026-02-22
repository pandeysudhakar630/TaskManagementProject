package org.springbootjpa.taskmanagement.repository;

import org.springbootjpa.taskmanagement.entity.Tasks;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepository extends JpaRepository<Tasks, Integer> {
}
