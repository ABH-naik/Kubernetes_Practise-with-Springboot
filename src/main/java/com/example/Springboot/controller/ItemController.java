package com.example.Springboot.controller;

import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/items")
public class ItemController {

    private Map<Integer, String> items = new HashMap<>();

    @GetMapping
    public Collection<String> getAllItems() {
        return items.values();
    }

    @GetMapping("/message")
    public String getMessage() {
        return "Congratualations! Your Spring Boot application is successfully deployed in k8s cluster.";
    }

    @GetMapping("/{id}")
    public String getItem(@PathVariable Integer id) {
        return items.getOrDefault(id, "Item not found");
    }

    @PostMapping
    public String addItem(@RequestParam String name) {
        int id = items.size() + 1;
        items.put(id, name);
        return "Item added with ID: " + id;
    }

    @PutMapping("/{id}")
    public String updateItem(@PathVariable Integer id, @RequestParam String name) {
        if (items.containsKey(id)) {
            items.put(id, name);
            return "Item updated";
        } else {
            return "Item not found";
        }
    }

    @DeleteMapping("/{id}")
    public String deleteItem(@PathVariable Integer id) {
        if (items.containsKey(id)) {
            items.remove(id);
            return "Item deleted";
        } else {
            return "Item not found";
        }
    }
}
