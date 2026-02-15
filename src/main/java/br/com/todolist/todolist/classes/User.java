package br.com.todolist.todolist.classes;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;


@Getter
@Setter
@Entity(name = "tb_users")
@Table(name= "tb_users")
@Data
public class User {

     @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
     private Long id;

     @Column(name = "users", unique = true)
     private String username;
     private String name;
     private String email;

     @CreationTimestamp // anotação usada para preencher a data do campo com o horario de criação.
     private LocalDateTime createdData;

}
