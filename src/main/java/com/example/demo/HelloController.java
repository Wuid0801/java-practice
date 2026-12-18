package com.example.demo;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping("/api")
public class HelloController {
    @GetMapping
    public String hello() {
        return "Hello, World!";
    }
    @PostMapping
    public String postMethod(@RequestBody String entity) {
        return entity;
    }
    @GetMapping("path/{id}")
    public String getMethod(@PathVariable String id) {
        return id;
    }
    @PatchMapping("path/{id}")
    public String patchMethod(@PathVariable String id, @RequestBody String entity) {
        return entity;
    }
    @PutMapping("path/{id}")
    public String putMethodName(@PathVariable String id, @RequestBody String entity) {
        return entity;
    }
    @DeleteMapping("path/{id}")
    public String deleteMethod(@PathVariable String id, @RequestBody String entity) {
        return entity;
    }

}