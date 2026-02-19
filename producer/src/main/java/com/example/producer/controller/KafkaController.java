package com.example.producer.controller;


import com.example.producer.entity.Employee;
import com.example.producer.service.KafkaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/kafka")
public class KafkaController {

    private final KafkaService kafkaService;

    public KafkaController(KafkaService kafkaService) {
        this.kafkaService = kafkaService;
    }

    @PostMapping("/add")
    public ResponseEntity<String> addemployee(@RequestBody Employee employee) {
        String emp = kafkaService.message(employee);
        return ResponseEntity.ok(emp);
    }

    @GetMapping()
    public String getMethodName() {
        return "Vanakam Da mapla";
    }
    
}

