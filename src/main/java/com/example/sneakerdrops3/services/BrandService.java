package com.example.sneakerdrops3.services;

import com.example.sneakerdrops3.models.Brand;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BrandService {

    private final List<Brand> brands = new ArrayList<>();

    public BrandService() {
    }

    public List<Brand> getAllBrands() {
        return brands;
    }

    public Brand getBrandById(int brandId) {

        for (Brand brand : brands) {

            if (brand.getBrandId() == brandId) {
                return brand;
            }
        }

        return null;
    }

    public void addBrand(Brand brand) {
        brands.add(brand);
    }

    public void deleteBrand(int brandId) {

        brands.removeIf(
                brand -> brand.getBrandId() == brandId
        );
    }
}