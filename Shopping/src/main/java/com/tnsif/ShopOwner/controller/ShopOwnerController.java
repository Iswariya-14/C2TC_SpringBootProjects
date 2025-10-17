package com.tnsif.ShopOwner.controller;

import com.tnsif.ShopOwner.entity.ShopOwner;
import com.tnsif.ShopOwner.service.ShopOwnerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/shopowners")
@CrossOrigin(origins = "http://localhost:4200") // Allows React frontend access
public class ShopOwnerController {

    @Autowired
    private ShopOwnerService shopOwnerService;

    // CREATE - POST
    @PostMapping
    public ShopOwner createShopOwner(@RequestBody ShopOwner shopOwner) {
        return shopOwnerService.saveShopOwner(shopOwner);
    }

    // READ - GET all
    @GetMapping
    public List<ShopOwner> getAllShopOwners() {
        return shopOwnerService.getAllShopOwners();
    }

    // READ - GET by ID
    @GetMapping("/{id}")
    public ResponseEntity<ShopOwner> getShopOwnerById(@PathVariable("id") int id) {
        Optional<ShopOwner> shopOwner = shopOwnerService.getShopOwnerById(id);
        return shopOwner.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // UPDATE - PUT
    @PutMapping("/{id}")
    public ResponseEntity<ShopOwner> updateShopOwner(@PathVariable("id") int id,
                                                     @RequestBody ShopOwner updatedShopOwner) {
        Optional<ShopOwner> existingShopOwner = shopOwnerService.getShopOwnerById(id);
        if (existingShopOwner.isPresent()) {
            ShopOwner shopOwner = existingShopOwner.get();
            shopOwner.setOwnerName(updatedShopOwner.getOwnerName());
            shopOwner.setEmail(updatedShopOwner.getEmail());
            shopOwner.setPhoneNumber(updatedShopOwner.getPhoneNumber());
            shopOwner.setShopName(updatedShopOwner.getShopName());
            shopOwner.setShopAddress(updatedShopOwner.getShopAddress());
            shopOwner.setCity(updatedShopOwner.getCity());
            shopOwner.setState(updatedShopOwner.getState());
            shopOwner.setCountry(updatedShopOwner.getCountry());
            shopOwner.setPostalCode(updatedShopOwner.getPostalCode());
            shopOwner.setRegistrationNumber(updatedShopOwner.getRegistrationNumber());
            return ResponseEntity.ok(shopOwnerService.saveShopOwner(shopOwner));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE - DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteShopOwner(@PathVariable("id") int id) {
        shopOwnerService.deleteShopOwner(id);
        return ResponseEntity.noContent().build();
    }
}
