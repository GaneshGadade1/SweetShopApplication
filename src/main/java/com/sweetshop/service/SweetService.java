package com.sweetshop.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sweetshop.model.Sweet;
import com.sweetshop.repository.ISweetRepository;

@Service
@Transactional
public class SweetService {

    private final ISweetRepository sRepo;

    public SweetService(ISweetRepository sRepo) 
    {
        this.sRepo = sRepo;
    }

    /* ================= ADD ================= */
    public Sweet addSweet(Sweet sweet)
    {
        if (sweet.getPrice() < 0 || sweet.getQuantity() < 0) 
        {
            throw new IllegalArgumentException("Price or quantity cannot be negative");
        }
        return sRepo.save(sweet);
    }

    /* ================= GET ALL ================= */
    public List<Sweet> getAllSweets() 
    {
        return sRepo.findAll();
    }

    /* ================= UPDATE ================= */
    public Sweet updateSweet(Long id, Sweet updatedSweet) 
    {

        Sweet existing = sRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Sweet not found"));

        if (updatedSweet.getPrice() < 0 || updatedSweet.getQuantity() < 0) {
            throw new IllegalArgumentException("Price or quantity cannot be negative");
        }

        existing.setName(updatedSweet.getName());
        existing.setCategory(updatedSweet.getCategory());
        existing.setPrice(updatedSweet.getPrice());
        existing.setQuantity(updatedSweet.getQuantity());

        return sRepo.save(existing); // ✅ persisted
    }

    /* ================= PURCHASE ================= */
    public Sweet purchaseSweet(Long id, int quantity) 
    {

        Sweet sweet = sRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Sweet not found"));

        if (quantity <= 0) {
            throw new IllegalArgumentException("Invalid quantity");
        }

        if (sweet.getQuantity() < quantity) {
            throw new IllegalArgumentException("Insufficient stock");
        }

        sweet.setQuantity(sweet.getQuantity() - quantity);

        return sRepo.save(sweet); // ✅ persists quantity change
    }

    /* ================= RESTOCK ================= */
    public Sweet restockSweet(Long id, int quantity) 
    {

        Sweet sweet = sRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Sweet not found"));

        if (quantity <= 0) {
            throw new IllegalArgumentException("Invalid quantity");
        }

        sweet.setQuantity(sweet.getQuantity() + quantity);

        return sRepo.save(sweet); // ✅ persists quantity change
    }

    /* ================= DELETE ================= */
    public void deleteSweetById(Long id) {
        if (!sRepo.existsById(id)) {
            throw new IllegalArgumentException("Sweet not found");
        }
        sRepo.deleteById(id);
    }

    /* ================= SEARCH ================= */
    public List<Sweet> searchSweets(String name, String category,
                                   Double minPrice, Double maxPrice) 
    {

        List<Sweet> all = sRepo.findAll();
        List<Sweet> result = new ArrayList<>();

        for (Sweet sweet : all) {

            if (name != null && !sweet.getName().equalsIgnoreCase(name))
                continue;

            if (category != null && !sweet.getCategory().equalsIgnoreCase(category))
                continue;

            if (minPrice != null && sweet.getPrice() < minPrice)
                continue;

            if (maxPrice != null && sweet.getPrice() > maxPrice)
                continue;

            result.add(sweet);
        }
        return result;
    }
}
