package com.example.sneakerdrops3.services;

import com.example.sneakerdrops3.models.Sneaker;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

public class SneakerService {
}

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class SneakerService {

    private final List<Sneaker> sneakers = new ArrayList<>();

    public SneakerService() {
    }

    public List<Sneaker> getAllSneakers() {
        return sneakers;
    }


    public Sneaker getSneakerById(int sneakerId) {

        for (Sneaker sneaker : sneakers) {

            if (sneaker.getSneakerId() == sneakerId) {
                return sneaker;
            }
        }

        return null;
    }

    public void addSneaker(Sneaker sneaker) {
        sneakers.add(sneaker);
    }

    public void deleteSneaker(int sneakerId) {

        sneakers.removeIf(
                sneaker -> sneaker.getSneakerId() == sneakerId
        );
    }
}