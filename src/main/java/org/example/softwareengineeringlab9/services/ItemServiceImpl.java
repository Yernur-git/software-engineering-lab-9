package org.example.softwareengineeringlab9.services;

import lombok.RequiredArgsConstructor;
import org.example.softwareengineeringlab9.entities.Item;
import org.example.softwareengineeringlab9.repositories.ItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class ItemServiceImpl implements ItemService {

    private final ItemRepository itemRepository;

    @Override
    public List<Item> getAllItems() {
        return itemRepository.findAll();
    }

    @Override
    public Item getItem(Long id) {
        return itemRepository.findById(id).orElse(null);
    }

    @Override
    public Item addItem(Item item) {
        return itemRepository.save(item);
    }

    @Override
    public Item updateItem(Item item) {
        if (Objects.isNull(item.getId())) {
            return null;
        }
        Item check = getItem(item.getId());
        if (Objects.isNull(check)) {
            return null;
        }
        return itemRepository.save(item);
    }

    @Override
    public void deleteItem(Long id) {
        itemRepository.deleteById(id);
    }
}
