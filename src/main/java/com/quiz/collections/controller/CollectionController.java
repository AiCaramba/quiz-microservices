package com.quiz.collections.controller;
import com.quiz.collections.dao.CollectionsRepository;
import com.quiz.collections.model.CollectionModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("api/v1")
@RestController
public class CollectionController {
    private final CollectionsRepository collectionsRepository;
    public CollectionController(CollectionsRepository collectionsRepository) {
        this.collectionsRepository = collectionsRepository;
    }

    @GetMapping("collections")
    public ResponseEntity<Object> getAll(@RequestBody CollectionModel body) {
        try {
            List<CollectionModel> collections = collectionsRepository.findAll();
            return ResponseEntity.ok().body(collections);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }

    @PostMapping("collections")
    public ResponseEntity<Object> create(@RequestBody CollectionModel body) {
        try {
            collectionsRepository.save(body);
            return ResponseEntity.ok().body(body.id);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }
}
