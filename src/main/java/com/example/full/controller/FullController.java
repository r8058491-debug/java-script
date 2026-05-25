package com.example.full.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.full.entity.FullEntity;
import com.example.full.service.FullService;

@RestController
@RequestMapping("/employees")
@CrossOrigin(origins = "http://localhost:4200")
public class FullController {
    
    @Autowired
    private FullService service;

    @PostMapping
    public FullEntity addEmployee(@RequestBody FullEntity employee){
        return service.saveEmployee(employee);
    }

    @GetMapping
    public List<FullEntity> getEmployees(){
        return service.getAllEmployees();
    }

    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable int id){
        service.deleteEmployee(id);
        return "Deleted Successfully";
    }
    

}
