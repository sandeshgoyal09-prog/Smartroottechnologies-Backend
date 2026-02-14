package com.example.demo;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entities.Client;
import com.example.demo.dao.IClientRepository;
import com.example.demo.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;

@RestController

public class ClientController {
    private final IClientRepository clientRepository;

    @Autowired
    private EmailService emailService;

    public ClientController(IClientRepository _clientRepository) {
        clientRepository = _clientRepository;
    }

    @RequestMapping(value = "/test", method = RequestMethod.GET)
    public String test() {
        System.out.println("this is home page");
        return "YOYOYT";
    }

    @PostMapping("/addclient")
    public ResponseEntity<Client> addClient(@RequestBody Client client) {
        Client saved = clientRepository.addClient(client);
        emailService.sendClientNotification(saved);

        return ResponseEntity.ok(saved);
    }
}