package org.example.softwareengineeringlab9.services;

import org.example.softwareengineeringlab9.entities.Item;

import java.util.List;

public interface ItemService {

    List<Item> getAllItems();

    Item getItem(Long id);

    Item addItem(Item item);

    Item updateItem(Item item);

    void deleteItem(Long id);
}
