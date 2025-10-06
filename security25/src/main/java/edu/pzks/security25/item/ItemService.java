package edu.pzks.security25.item;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ItemService {

    private final ItemRepository repository;

    @PostConstruct
    void init() {
        repository.deleteAll();
        repository.saveAll(Arrays.asList(
                new Item("1", "name1", "description1"),
                new Item("2", "name2", "description2"),
                new Item("3", "name3", "description3")
        ));
    }

    public List<Item> getAll() {
        return repository.findAll();
    }

    public Item getById(String id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteById(String id) {
        repository.deleteById(id);
    }

    public Item create(Item item) {
        return repository.save(item);
    }

    public Item update(Item item) {
        if (repository.existsById(item.getId())) {
            return repository.save(item);
        }
        return null; 
    }
}