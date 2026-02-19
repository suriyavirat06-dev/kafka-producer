package com.example.producer.service;

import com.example.producer.entity.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaService {

    @Autowired
    private KafkaTemplate<String, Employee> kafkaTemplate;

    public String message(Employee  employee) {

        kafkaTemplate.send("suriya", "employee", employee);
        return "Message Sent to  kafka service: ";
    }
}
