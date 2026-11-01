package com.furniture.furnitureecommerce.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.furniture.furnitureecommerce.domain.ProductLine;
import com.furniture.furnitureecommerce.repository.ProductLineRepository;

@Service
public class ProductLineService {

    @Autowired
    private ProductLineRepository productLineRepository;

    public String save(ProductLine productLine) {
        productLineRepository.save(productLine);
        return "Product line saved successfully";
    }

    public List<ProductLine> findAll() {
        return productLineRepository.findAll();
    }

    public Optional<ProductLine> findById(UUID id) {
        return productLineRepository.findById(id);
    }

    public boolean existsById(UUID id) {
        return productLineRepository.existsById(id);
    }

    public String update(UUID id, ProductLine updated) {
        Optional<ProductLine> found = productLineRepository.findById(id);
        if (found.isEmpty()) {
            return "The product line with that id does not exist";
        }
        ProductLine db = found.get();
        db.setName(updated.getName());
        productLineRepository.save(db);
        return "Product line updated successfully";
    }

    public String delete(UUID id) {
        if (!productLineRepository.existsById(id)) {
            return "The product line with that id does not exist";
        }
        productLineRepository.deleteById(id);
        return "Product line deleted successfully";
    }

    // C3
    public List<ProductLine> findUnused() {
        return productLineRepository.findUnusedProductLines();
    }
}
