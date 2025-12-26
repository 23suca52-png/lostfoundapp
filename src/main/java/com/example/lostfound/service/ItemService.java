package com.example.lostfound.service;

import com.example.lostfound.model.Item;
import com.example.lostfound.repository.ItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemService {

    private final ItemRepository repo;

    public ItemService(ItemRepository repo) {
        this.repo = repo;
    }

    public Item save(Item item) {
        return repo.save(item);
    }

    public List<Item> getAll() {
        return repo.findAll();
    }

    public void delete(String id) {
        repo.deleteById(id);
    }
    public Item update(String id, Item item) {
        item.setId(id);
        return repo.save(item);
    }
}
