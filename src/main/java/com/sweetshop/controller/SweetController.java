package com.sweetshop.controller;

import com.sweetshop.model.Sweet;
import com.sweetshop.service.SweetService;

import java.util.List;

import org.springframework.boot.diagnostics.FailureAnalysisReporter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/sweets")
public class SweetController 
{

    private final SweetService sweetService;

    public SweetController(SweetService sweetService) 
    {
        this.sweetService = sweetService;
    }

    @PostMapping
    public ResponseEntity<Sweet> addSweet(@RequestBody Sweet sweet) 
    {
        Sweet saved = sweetService.addSweet(sweet);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }
    
    @GetMapping
    public ResponseEntity<List<Sweet>> getAllSweets() 
    {
        return ResponseEntity.ok(sweetService.getAllSweets());
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<Sweet>> searchSweets(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice) 
    {

        return ResponseEntity.ok(
                sweetService.searchSweets(name, category, minPrice, maxPrice)
        );
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSweet(@PathVariable Long id)
    {
    	sweetService.deleteSweetById(id);
    	return ResponseEntity.noContent().build();
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Sweet> updateSweet(@PathVariable Long id,@RequestBody Sweet sweet)
    {	
    	Sweet updated=sweetService.updateSweet(id, sweet);
    	return ResponseEntity.ok(updated);
    }
    
    @PostMapping("/{id}/purchase")
    public ResponseEntity<Sweet> purchaseSweet(
            @PathVariable Long id,
            @RequestParam int quantity)
    {

        Sweet updated = sweetService.purchaseSweet(id, quantity);
        return ResponseEntity.ok(updated);
    }

    @PostMapping("/{id}/restock")
    public ResponseEntity<Sweet> restockSweet(
            @PathVariable Long id,
            @RequestParam int quantity)
    {

        Sweet updated = sweetService.restockSweet(id, quantity);
        return ResponseEntity.ok(updated);
    }


}
