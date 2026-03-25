package com.afan.academy.controller;

import com.afan.academy.entity.Instructor;
import com.afan.academy.repository.InstructorRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/instructors")
public class InstructorController {

    private final InstructorRepository repository;

    public InstructorController(InstructorRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Instructor> list() {
        return repository.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Instructor create(@RequestBody Instructor instructor) {
        return repository.save(instructor);
    }
}