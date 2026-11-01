package com.furniture.furnitureecommerce.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.furniture.furnitureecommerce.domain.Showroom;
import com.furniture.furnitureecommerce.repository.ShowroomRepository;

@Service
public class ShowroomService {

    @Autowired
    private ShowroomRepository showroomRepository;

    public String save(Showroom showroom) {
        showroomRepository.save(showroom);
        return "Showroom saved successfully";
    }

    public List<Showroom> findAll() {
        return showroomRepository.findAll();
    }

    public Optional<Showroom> findById(UUID id) {
        return showroomRepository.findById(id);
    }

    public boolean existsById(UUID id) {
        return showroomRepository.existsById(id);
    }

    public String update(UUID id, Showroom updated) {
        Optional<Showroom> found = showroomRepository.findById(id);
        if (found.isEmpty()) {
            return "The showroom with that id does not exist";
        }
        Showroom db = found.get();
        db.setShowroomNumber(updated.getShowroomNumber());
        db.setName(updated.getName());
        showroomRepository.save(db);
        return "Showroom updated successfully";
    }

    public String delete(UUID id) {
        if (!showroomRepository.existsById(id)) {
            return "The showroom with that id does not exist";
        }
        showroomRepository.deleteById(id);
        return "Showroom deleted successfully";
    }

    // C2
    public List<Showroom> findFree() {
        return showroomRepository.findFreeShowrooms();
    }
}
