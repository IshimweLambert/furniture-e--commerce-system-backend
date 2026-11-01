package com.furniture.furnitureecommerce.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.furniture.furnitureecommerce.domain.Salesperson;
import com.furniture.furnitureecommerce.repository.SalespersonRepository;
import com.furniture.furnitureecommerce.domain.ProductLine;
import com.furniture.furnitureecommerce.domain.Showroom;
import com.furniture.furnitureecommerce.repository.ProductLineRepository;
import com.furniture.furnitureecommerce.repository.ShowroomRepository;

@Service
public class SalespersonService {

    @Autowired
    private SalespersonRepository salespersonRepository;

    @Autowired
    private ProductLineRepository productLineRepository;

    @Autowired
    private ShowroomRepository showroomRepository;

    public String save(Salesperson salesperson) {
        salespersonRepository.save(salesperson);
        return "Salesperson saved successfully";
    }

    public List<Salesperson> findAll() {
        return salespersonRepository.findAll();
    }

    public Optional<Salesperson> findById(UUID id) {
        return salespersonRepository.findById(id);
    }

    public boolean existsById(UUID id) {
        return salespersonRepository.existsById(id);
    }

    public String update(UUID id, Salesperson updated) {
        Optional<Salesperson> found = salespersonRepository.findById(id);
        if (found.isEmpty()) {
            return "The salesperson with that id does not exist";
        }
        Salesperson db = found.get();
        db.setFirstName(updated.getFirstName());
        db.setLastName(updated.getLastName());
        db.setEmail(updated.getEmail());
        if (updated.getShowroom() != null) {
            db.setShowroom(updated.getShowroom());
        }
        if (updated.getProductLines() != null && !updated.getProductLines().isEmpty()) {
            db.setProductLines(updated.getProductLines());
        }
        salespersonRepository.save(db);
        return "Salesperson updated successfully";
    }

    public String delete(UUID id) {
        if (!salespersonRepository.existsById(id)) {
            return "The salesperson with that id does not exist";
        }
        salespersonRepository.deleteById(id);
        return "Salesperson deleted successfully";
    }

    // C1
    public List<Salesperson> findByProductLine(String name) {
        return salespersonRepository.findByProductLineName(name);
    }

    // D3: many-to-many, the owner (Salesperson) holds the list, so we save the salesperson
    @Transactional
    public String addProductLine(UUID salespersonId, UUID productLineId) {
        Optional<Salesperson> foundSalesperson = salespersonRepository.findById(salespersonId);
        if (foundSalesperson.isEmpty()) {
            return "The salesperson with that id does not exist";
        }
        Optional<ProductLine> foundLine = productLineRepository.findById(productLineId);
        if (foundLine.isEmpty()) {
            return "That product line does not exist";
        }
        Salesperson salesperson = foundSalesperson.get();
        ProductLine productLine = foundLine.get();
        for (ProductLine held : salesperson.getProductLines()) {
            if (held.getId().equals(productLine.getId())) {
                return "The salesperson already has that product line";
            }
        }
        salesperson.getProductLines().add(productLine);
        salespersonRepository.save(salesperson);
        return "Product line added to the salesperson";
    }

    // D4
    public String changeShowroom(UUID salespersonId, int showroomNumber) {
        Optional<Salesperson> foundSalesperson = salespersonRepository.findById(salespersonId);
        if (foundSalesperson.isEmpty()) {
            return "The salesperson with that id does not exist";
        }
        Optional<Showroom> foundShowroom = showroomRepository.findByShowroomNumber(showroomNumber);
        if (foundShowroom.isEmpty()) {
            return "The showroom with that showroomNumber does not exist";
        }
        Salesperson salesperson = foundSalesperson.get();
        Showroom showroom = foundShowroom.get();
        if (salespersonRepository.existsByShowroomAndIdNot(showroom, salespersonId)) {
            return "That showroom is taken by another salesperson";
        }
        salesperson.setShowroom(showroom);
        salespersonRepository.save(salesperson);
        return "Showroom changed successfully";
    }
}
