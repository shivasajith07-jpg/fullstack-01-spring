package com.unnathy.learning_fullstack.customer;

import java.util.List;
import org.springframework.web.bind.annotation.*;


@RestController
public class CustomerController {
    private final CustomerRepo customerRepo;
    public CustomerController(CustomerRepo customerRepo) {
        this.customerRepo = customerRepo;
    }

    @GetMapping("/customer_RL")
    public List<Customer> getCustomer() {
        return customerRepo.findAll();
    }

    @PostMapping("/customer_RL")
    public void postCustomer(@RequestBody Customer customer) {
        customerRepo.save(customer);
    }

    @DeleteMapping("/customer_RL/{id}")
    public void deleteCustomer(@PathVariable int id){
        customerRepo.deleteById(id);
    }

}