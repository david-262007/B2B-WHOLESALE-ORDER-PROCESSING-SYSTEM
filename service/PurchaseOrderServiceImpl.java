package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.PurchaseOrder;
import com.examly.springapp.repository.PurchaseOrderRepo;

@Service
public class PurchaseOrderServiceImpl implements PurchaseOrderService {

  
    private PurchaseOrderRepo purchaseOrderRepo;
    public PurchaseOrderServiceImpl(PurchaseOrderRepo purchaseOrderRepo){
        this.purchaseOrderRepo=purchaseOrderRepo;
    }

    @Override
    @SuppressWarnings("null")
    public PurchaseOrder addPurchaseOrder(PurchaseOrder purchaseOrder) {
        return purchaseOrderRepo.save(purchaseOrder);
    }

    @Override
    public List<PurchaseOrder> getAllPurchaseOrder() {
        return purchaseOrderRepo.findAll();
    }

    @Override
    @SuppressWarnings("null")
    public PurchaseOrder getPurchaseOrderById(Long id) {
        return purchaseOrderRepo.findById(id).orElse(null);
    }

    @Override
    @SuppressWarnings("null")
    public PurchaseOrder updatePurchaseOrder(Long id, PurchaseOrder purchaseOrder) {
        PurchaseOrder existingOrder = purchaseOrderRepo.findById(id).orElse(null);

        if (existingOrder == null) {
            return null;
        }

        // ✅ update ONLY fields that exist in your entity
        existingOrder.setOrderNumber(purchaseOrder.getOrderNumber());
        existingOrder.setStatus(purchaseOrder.getStatus());
        existingOrder.setSupplier(purchaseOrder.getSupplier());

        return purchaseOrderRepo.save(existingOrder);
    }
}
