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
import org.springframework.web.bind.annotation.PatchMapping;
import com.furniture.furnitureecommerce.domain.Salesperson;
import com.furniture.furnitureecommerce.service.SalespersonService;

@RestController
@RequestMapping("/api/salespersons")
public class SalespersonController {

    @Autowired
    private SalespersonService salespersonService;

    @PostMapping("/save")
    public ResponseEntity<String> save(@RequestBody Salesperson salesperson) {
        String message = salespersonService.save(salesperson);
        return new ResponseEntity<>(message, HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAll() {
        return new ResponseEntity<>(salespersonService.findAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable UUID id) {
        Optional<Salesperson> found = salespersonService.findById(id);
        if (found.isEmpty()) {
            return new ResponseEntity<>("The salesperson with that id does not exist", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(found.get(), HttpStatus.OK);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> update(@PathVariable UUID id, @RequestBody Salesperson salesperson) {
        String message = salespersonService.update(id, salesperson);
        if (message.equals("Salesperson updated successfully")) {
            return new ResponseEntity<>(message, HttpStatus.OK);
        }
        return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable UUID id) {
        String message = salespersonService.delete(id);
        if (message.equals("Salesperson deleted successfully")) {
            return new ResponseEntity<>(message, HttpStatus.OK);
        }
        return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
    }

    // C1
    @GetMapping("/by-product-line")
    public ResponseEntity<?> getByProductLine(@RequestParam String name) {
        return new ResponseEntity<>(salespersonService.findByProductLine(name), HttpStatus.OK);
    }

    // D3
    @PutMapping("/{salespersonId}/product-lines/{productLineId}")
    public ResponseEntity<String> addProductLine(@PathVariable UUID salespersonId, @PathVariable UUID productLineId) {
        String message = salespersonService.addProductLine(salespersonId, productLineId);
        if (message.equals("Product line added to the salesperson")) {
            return new ResponseEntity<>(message, HttpStatus.OK);
        } else if (message.contains("does not exist")) {
            return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
        } else {
            return new ResponseEntity<>(message, HttpStatus.CONFLICT);
        }
    }

    // D4
    @PatchMapping("/{salespersonId}/showroom")
    public ResponseEntity<String> changeShowroom(@PathVariable UUID salespersonId, @RequestParam int showroomNumber) {
        String message = salespersonService.changeShowroom(salespersonId, showroomNumber);
        if (message.equals("Showroom changed successfully")) {
            return new ResponseEntity<>(message, HttpStatus.OK);
        } else if (message.contains("does not exist")) {
            return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
        } else {
            return new ResponseEntity<>(message, HttpStatus.CONFLICT);
        }
    }
}
