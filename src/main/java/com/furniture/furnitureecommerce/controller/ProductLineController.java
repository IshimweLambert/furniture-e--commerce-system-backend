package com.furniture.furnitureecommerce.controller;

import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.furniture.furnitureecommerce.domain.ProductLine;
import com.furniture.furnitureecommerce.service.ProductLineService;

@RestController
@RequestMapping("/api/product-lines")
public class ProductLineController {

    @Autowired
    private ProductLineService productLineService;

    @PostMapping("/save")
    public ResponseEntity<String> save(@RequestBody ProductLine productLine) {
        String message = productLineService.save(productLine);
        return new ResponseEntity<>(message, HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAll() {
        return new ResponseEntity<>(productLineService.findAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable UUID id) {
        Optional<ProductLine> found = productLineService.findById(id);
        if (found.isEmpty()) {
            return new ResponseEntity<>("The product line with that id does not exist", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(found.get(), HttpStatus.OK);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> update(@PathVariable UUID id, @RequestBody ProductLine productLine) {
        String message = productLineService.update(id, productLine);
        if (message.equals("Product line updated successfully")) {
            return new ResponseEntity<>(message, HttpStatus.OK);
        }
        return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable UUID id) {
        String message = productLineService.delete(id);
        if (message.equals("Product line deleted successfully")) {
            return new ResponseEntity<>(message, HttpStatus.OK);
        }
        return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
    }

    // C3
    @GetMapping("/unused")
    public ResponseEntity<?> getUnused() {
        return new ResponseEntity<>(productLineService.findUnused(), HttpStatus.OK);
    }
}
