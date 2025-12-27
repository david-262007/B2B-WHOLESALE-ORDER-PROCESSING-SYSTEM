package com.examly.springapp.service;

import java.util.List;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Supplier;
import com.examly.springapp.repository.SupplierRepo;

@Service
public class SupplierServiceImpl implements SupplierService {

    private SupplierRepo supplierRepo;
  public SupplierServiceImpl(SupplierRepo supplierRepo){
        this.supplierRepo=supplierRepo;
  }

    @Override
    @SuppressWarnings("null")
    public Supplier addSupplier(Supplier supplier) {
        return supplierRepo.save(supplier);
    }

    @Override
    public List<Supplier> getAllSupplier() {
        return supplierRepo.findAll();
    }

    @Override
    @SuppressWarnings("null")
    public Supplier getSupplierById(Long id) {
        return supplierRepo.findById(id).orElse(null);
    }

    @Override
    @SuppressWarnings("null")
    public Supplier updateSupplier(Long id, Supplier supplier) {
        Supplier existingSupplier = supplierRepo.findById(id).orElse(null);

        if (existingSupplier == null) {
            return null;
        }

        // ✅ update ONLY fields present in your entity
        existingSupplier.setSupplierName(supplier.getSupplierName());
        existingSupplier.setEmail(supplier.getEmail());

        return supplierRepo.save(existingSupplier);
    }
}
