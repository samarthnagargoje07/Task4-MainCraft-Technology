package com.samarth.Task4.controller;

import com.samarth.Task4.entity.Contact;
import com.samarth.Task4.repository.ContactRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contacts")
public class ContactController {

    private final ContactRepository repo;

    public ContactController(ContactRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Contact> getAll() {
        return repo.findAll();
    }
}