package org.example.softwareengineeringlab9.controllers;


import org.example.softwareengineeringlab9.entities.Country;
import org.example.softwareengineeringlab9.entities.Item;
import org.example.softwareengineeringlab9.repositories.CountryRepository;
import org.example.softwareengineeringlab9.services.ItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class ItemRestController {

    private final ItemService itemService;
    private final CountryRepository countryRepository;

    @GetMapping("/items")
    public List<Item> getItems() {
        return itemService.getAllItems();
    }

    @GetMapping("/items/{id}")
    public Item getItem(@PathVariable Long id) {
        return itemService.getItem(id);
    }

    @PostMapping("/items")
    public Item addItem(@RequestBody ItemRequest request) {
        Country country = countryRepository.findById(request.getManufacturerId()).orElse(null);
        if (country == null) {
            return null;
        }
        Item item = new Item();
        item.setName(request.getName());
        item.setPrice(request.getPrice());
        item.setQuantity(request.getQuantity());
        item.setManufacturer(country);
        return itemService.addItem(item);
    }

    @PutMapping("/items/{id}")
    public Item updateItem(@PathVariable Long id,
                           @RequestBody ItemRequest request) {
        Item item = itemService.getItem(id);
        Country country = countryRepository.findById(request.getManufacturerId()).orElse(null);
        if (item == null || country == null) {
            return null;
        }
        item.setName(request.getName());
        item.setPrice(request.getPrice());
        item.setQuantity(request.getQuantity());
        item.setManufacturer(country);
        return itemService.updateItem(item);
    }

    @DeleteMapping("/items/{id}")
    public void deleteItem(@PathVariable Long id) {
        itemService.deleteItem(id);
    }

    public static class ItemRequest {
        private String name;
        private int price;
        private int quantity;
        private Long manufacturerId;

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public int getPrice() { return price; }
        public void setPrice(int price) { this.price = price; }

        public int getQuantity() { return quantity; }
        public void setQuantity(int quantity) { this.quantity = quantity; }

        public Long getManufacturerId() { return manufacturerId; }
        public void setManufacturerId(Long manufacturerId) { this.manufacturerId = manufacturerId; }
    }
}

