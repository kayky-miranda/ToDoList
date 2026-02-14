package br.com.todolist.todolist.classes;

import lombok.Getter;
import lombok.Setter;

public class User {


     @Getter
     @Setter
     private Long id;
     private String username;
     private String email;

     public void setName(String username) {
          this.username = username;
     }

     public String getName() {
          return username;
     }

}
