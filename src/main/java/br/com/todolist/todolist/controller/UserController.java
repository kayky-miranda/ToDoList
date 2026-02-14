package br.com.todolist.todolist.controller;

import br.com.todolist.todolist.classes.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/hub")
public class UserController {

    @PostMapping("/")
    public void create(@RequestBody User user){
        System.out.println(user.getUsername());
    }
}
