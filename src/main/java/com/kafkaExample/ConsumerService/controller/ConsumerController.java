package com.kafkaExample.ConsumerService.controller;

import com.kafkaExample.ConsumerService.service.ReceiverService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/read")
public class ConsumerController {

    @Autowired
    private ReceiverService receiverService;


    @GetMapping
    public List<String> readMessages(){
        return receiverService.readMessages();
    }
}
