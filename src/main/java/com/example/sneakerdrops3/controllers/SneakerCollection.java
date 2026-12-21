package com.example.sneakerdrops3.controllers;


import com.example.sneakerdrops3.models.Sneaker;
import com.example.sneakerdrops3.service.SneakerService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sneakers")
public class SneakerController {

    private final SneakerService sneakerService;

    public SneakerController(SneakerService sneakerService) {
        this.sneakerService = sneakerService;
    }

    @GetMapping
    public List<Sneaker> getAllSneakers() {
        return sneakerService.getAllSneakers();
    }

    @GetMapping("/{sneakerId}")
    public ResponseEntity<Sneaker> getSneakerById(
            @PathVariable int sneakerId) {

        Sneaker sneaker = sneakerService.getSneakerById(sneakerId);

        if (sneaker == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(sneaker);
    }

    @PostMapping
    public ResponseEntity<Sneaker> addSneaker(
            @RequestBody Sneaker sneaker) {

        sneakerService.addSneaker(sneaker);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(sneaker);
    }

    @DeleteMapping("/{sneakerId}")
    public ResponseEntity<Void> deleteSneaker(
            @PathVariable int sneakerId) {

        Sneaker sneaker = sneakerService.getSneakerById(sneakerId);

        if (sneaker == null) {
            return ResponseEntity.notFound().build();
        }

        sneakerService.deleteSneaker(sneakerId);

        return ResponseEntity.noContent().build();
    }
}