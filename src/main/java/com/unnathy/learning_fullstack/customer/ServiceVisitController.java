package com.unnathy.learning_fullstack.customer;

import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
public class ServiceVisitController {
    private final ServiceVisitRepo serviceVisitRepo;
    public ServiceVisitController(ServiceVisitRepo serviceVisitRepo){
        this.serviceVisitRepo = serviceVisitRepo;
    }

    @GetMapping ("/ServiceVisit")
    public List<ServiceVisit> getServiceVisit(){
        return serviceVisitRepo.findAll();
    }
}