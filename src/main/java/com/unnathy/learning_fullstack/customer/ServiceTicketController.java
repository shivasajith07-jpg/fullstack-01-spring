package com.unnathy.learning_fullstack.customer;

import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
public class ServiceTicketController {
    private final ServiceTicketRepo serviceTicketRepo;
    public ServiceTicketController(ServiceTicketRepo serviceTicketRepo){
        this.serviceTicketRepo = serviceTicketRepo;
    }

    @GetMapping ("/ServiceTicket")
    public List<ServiceTicket> getServiceTicket(){
        return serviceTicketRepo.findAll();
    }

}



