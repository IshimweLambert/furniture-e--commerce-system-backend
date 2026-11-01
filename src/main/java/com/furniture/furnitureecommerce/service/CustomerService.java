package com.furniture.furnitureecommerce.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.furniture.furnitureecommerce.domain.Customer;
import com.furniture.furnitureecommerce.repository.CustomerRepository;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    public String save(Customer customer) {
        customerRepository.save(customer);
        return "Customer saved successfully";
    }

    public List<Customer> findAll() {
        return customerRepository.findAll();
    }

    public Optional<Customer> findById(UUID id) {
        return customerRepository.findById(id);
    }

    public boolean existsById(UUID id) {
        return customerRepository.existsById(id);
    }

    public String update(UUID id, Customer updated) {
        Optional<Customer> found = customerRepository.findById(id);
        if (found.isEmpty()) {
            return "The customer with that id does not exist";
        }
        Customer db = found.get();
        db.setFirstName(updated.getFirstName());
        db.setLastName(updated.getLastName());
        db.setCustomerNumber(updated.getCustomerNumber());
        db.setEmail(updated.getEmail());
        db.setPhone(updated.getPhone());
        customerRepository.save(db);
        return "Customer updated successfully";
    }

    public String delete(UUID id) {
        if (!customerRepository.existsById(id)) {
            return "The customer with that id does not exist";
        }
        customerRepository.deleteById(id);
        return "Customer deleted successfully";
    }

    // B1
    public List<Customer> findByLastName(String lastName) {
        return customerRepository.findByLastNameIgnoreCaseOrderByFirstNameAsc(lastName);
    }

    // C4
    public List<Customer> findOfSalesperson(UUID salespersonId) {
        return customerRepository.findCustomersOfSalesperson(salespersonId);
    }
}
