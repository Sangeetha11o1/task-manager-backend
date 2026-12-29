package edu.sr.taskmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.sr.taskmanager.model.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {

}
