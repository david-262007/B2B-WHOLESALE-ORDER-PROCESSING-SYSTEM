package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.CustomerReturn;
import com.examly.springapp.service.CustomerReturnService;

@RestController
@RequestMapping("/api/customer-returns")
public class CustomerReturnController {

    private final CustomerReturnService customerReturnService;

    public CustomerReturnController(CustomerReturnService customerReturnService) {
        this.customerReturnService = customerReturnService;
    }

    // Add customer return
    @PostMapping
    public ResponseEntity<CustomerReturn> addCustomerReturn(@RequestBody CustomerReturn customerReturn) {
        CustomerReturn savedReturn = customerReturnService.addCustomerReturn(customerReturn);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedReturn);
    }

    // Get all customer returns
    @GetMapping
    public ResponseEntity<List<CustomerReturn>> getAllCustomerReturns() {
        List<CustomerReturn> returns = customerReturnService.getAllCustomerReturn();
        return ResponseEntity.ok(returns);
    }

    // Get customer return by ID
    @GetMapping("/{id}")
    public ResponseEntity<CustomerReturn> getCustomerReturnById(@PathVariable Long id) {
        CustomerReturn customerReturn = customerReturnService.getCustomerReturnById(id);
        if (customerReturn == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(customerReturn);
    }
}
