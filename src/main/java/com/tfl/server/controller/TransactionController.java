package com.tfl.server.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tfl.server.dto.TransactionRequestXml;
import com.tfl.server.dto.TransactionResponse;
import com.tfl.server.service.TransactionService;

@RestController
@RequestMapping("/server/transaction")
public class TransactionController {

    private final TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    @PostMapping(value = "/process", consumes = MediaType.APPLICATION_XML_VALUE)
    public TransactionResponse process(@RequestBody TransactionRequestXml request) {
        return service.process(request);
    }
}
