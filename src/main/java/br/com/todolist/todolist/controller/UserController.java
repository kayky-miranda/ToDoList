package br.com.todolist.todolist.controller;

import br.com.todolist.todolist.classes.User;
import br.com.todolist.todolist.repository.IUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/hub")
public class    UserController {

    private IUserRepository userRepository;

    @PostMapping("/")
    public User create(@RequestBody User user){
        var userCreated = this.userRepository.save(user);
        return (User) userCreated;
    }
}
