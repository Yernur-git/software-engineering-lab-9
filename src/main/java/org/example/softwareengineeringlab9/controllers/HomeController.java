package org.example.softwareengineeringlab9.controllers;

import lombok.RequiredArgsConstructor;
import org.example.softwareengineeringlab9.entities.Country;
import org.example.softwareengineeringlab9.entities.Item;
import org.example.softwareengineeringlab9.repositories.CountryRepository;
import org.example.softwareengineeringlab9.services.ItemService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class HomeController {

    private final ItemService itemService;
    private final CountryRepository countryRepository;

    @GetMapping(value = "/")
    public String indexPage(Model model) {
        List<Item> items = itemService.getAllItems();
        List<Country> countries = countryRepository.findAll();
        model.addAttribute("items", items);
        model.addAttribute("countries", countries);
        return "index";
    }

    @PostMapping(value = "/additem")
    public String addItem(@RequestParam(name = "name") String name,
                          @RequestParam(name = "price") int price,
                          @RequestParam(name = "quantity") int quantity,
                          @RequestParam(name = "countryId") Long countryId) {

        Country country = countryRepository.findById(countryId).orElse(null);
        if (country != null) {
            Item item = new Item();
            item.setName(name);
            item.setPrice(price);
            item.setQuantity(quantity);
            item.setManufacturer(country);
            itemService.addItem(item);
        }
        return "redirect:/";
    }

    @GetMapping(value = "/details/{itemId}")
    public String detailsPage(Model model,
                              @PathVariable(name = "itemId") Long id) {
        Item item = itemService.getItem(id);
        List<Country> countries = countryRepository.findAll();
        model.addAttribute("item", item);
        model.addAttribute("countries", countries);
        return "details";
    }

    @PostMapping(value = "/saveitem")
    public String saveItem(@RequestParam(name = "id") Long id,
                           @RequestParam(name = "name") String name,
                           @RequestParam(name = "price") int price,
                           @RequestParam(name = "quantity") int quantity,
                           @RequestParam(name = "countryId") Long countryId) {

        Item item = itemService.getItem(id);
        Country country = countryRepository.findById(countryId).orElse(null);
        if (item != null && country != null) {
            item.setName(name);
            item.setPrice(price);
            item.setQuantity(quantity);
            item.setManufacturer(country);
            itemService.updateItem(item);
            return "redirect:/details/" + id;
        }
        return "redirect:/";
    }

    @PostMapping(value = "/deleteitem")
    public String deleteItem(@RequestParam(name = "id") Long id) {
        itemService.deleteItem(id);
        return "redirect:/";
    }
}