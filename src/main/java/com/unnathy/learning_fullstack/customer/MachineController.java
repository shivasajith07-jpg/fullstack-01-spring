package com.unnathy.learning_fullstack.customer;

import java.util.List;
import org.springframework.web.bind.annotation.*;


@RestController
public class MachineController {
    private final MachineRepo machineRepo;
    public MachineController(MachineRepo machineRepo){
        this.machineRepo = machineRepo;
    }

    @GetMapping("/machine")
    public List<Machine> getMachine(){
        return machineRepo.findAll();
    }

}