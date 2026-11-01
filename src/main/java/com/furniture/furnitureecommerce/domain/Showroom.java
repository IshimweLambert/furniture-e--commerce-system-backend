package com.furniture.furnitureecommerce.domain;

import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "showroom")
public class Showroom {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private int showroomNumber;

    private String name;

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public int getShowroomNumber() { return showroomNumber; }
    public void setShowroomNumber(int showroomNumber) { this.showroomNumber = showroomNumber; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
