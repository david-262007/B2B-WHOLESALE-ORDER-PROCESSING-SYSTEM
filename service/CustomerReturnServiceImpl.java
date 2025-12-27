package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.CustomerReturn;
import com.examly.springapp.repository.CustomerReturnRepo;

@Service
public class CustomerReturnServiceImpl implements CustomerReturnService {

    
    private CustomerReturnRepo customerReturnRepo;
    public CustomerReturnServiceImpl(CustomerReturnRepo customerReturnRepo){
        this.customerReturnRepo=customerReturnRepo;
    }

    @Override
    @SuppressWarnings("null")
    public CustomerReturn addCustomerReturn(CustomerReturn customerReturn) {
        return customerReturnRepo.save(customerReturn);
    }

    @Override
    public List<CustomerReturn> getAllCustomerReturn() {
        return customerReturnRepo.findAll();
    }

    @Override
    @SuppressWarnings("null")
    public CustomerReturn getCustomerReturnById(Long id) {
        return customerReturnRepo.findById(id).orElse(null);
    }
}
