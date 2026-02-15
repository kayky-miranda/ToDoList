package br.com.todolist.todolist.repository;

import br.com.todolist.todolist.classes.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IUserRepository extends JpaRepository<User, Long> {
}
