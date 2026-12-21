package com.example.sneakerdrops3.services;

import com.example.sneakerdrops3.models.Catalog;
import com.example.sneakerdrops3.models.Sneaker;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CatalogService {

    private final SneakerService sneakerService;
    private final BrandService brandService;

    public CatalogService(SneakerService sneakerService,
                          BrandService brandService) {

        this.sneakerService = sneakerService;
        this.brandService = brandService;
    }

    public List<Sneaker> getAllSneakers() {
        return sneakerService.getAllSneakers();
    }

    public Sneaker getSneakerById(int sneakerId) {

        for (Sneaker sneaker : getAllSneakers()) {

            if (sneaker.getSneakerId() == sneakerId) {
                return sneaker;
            }
        }

        return null;
    }

    public Catalog getCatalog() {

        return new Catalog(
                sneakerService.getAllSneakers(),
                brandService.getAllBrands()
        );
    }
}