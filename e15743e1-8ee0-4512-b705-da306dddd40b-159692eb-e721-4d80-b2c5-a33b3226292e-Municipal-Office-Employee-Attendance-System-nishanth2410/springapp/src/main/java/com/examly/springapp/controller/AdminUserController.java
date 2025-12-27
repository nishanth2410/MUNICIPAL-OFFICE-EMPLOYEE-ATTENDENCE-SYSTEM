package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.AdminUser;
import com.examly.springapp.model.Employee;
import com.examly.springapp.repository.AdminUserRepository;

import jakarta.websocket.server.PathParam;


@RestController
@RequestMapping("/admin")
public class AdminUserController {
    @Autowired
    private AdminUserRepository repo;
    @GetMapping
    public List<AdminUser> getAllUser(){
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<AdminUser> getAdminById(@PathVariable int id){
        AdminUser adminUser = repo.findById(id).orElse(null);
        if(adminUser == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return new ResponseEntity<>(adminUser,HttpStatus.OK);
    }


    @DeleteMapping("/{id}")
    public void deleteAdminUser(@PathVariable int id){
        //comment
    }

        @PostMapping("/create")
    public ResponseEntity<AdminUser> addAdminUser(@RequestBody AdminUser adminUser){
        try{
            repo.save(adminUser);
            return new ResponseEntity<>(adminUser,HttpStatus.OK);
        }
        catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        
        }
    }


     @PutMapping("/{id}")
    public ResponseEntity<AdminUser> addAdminUser(@PathVariable int id,@RequestBody AdminUser adminUser){
        AdminUser existing = repo.findById(id).orElse(null);
        if(existing == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();

        }
        existing.setUsername(adminUser.getUsername());
        existing.setPassword(adminUser.getPassword());

        repo.save(existing);
        return new ResponseEntity<>(existing,HttpStatus.OK);

    }
}
