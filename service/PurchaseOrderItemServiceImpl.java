package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.PurchaseOrderItem;
import com.examly.springapp.repository.PurchaseOrderItemRepo;

@Service
public class PurchaseOrderItemServiceImpl implements PurchaseOrderItemService {

   
    private PurchaseOrderItemRepo purchaseOrderItemRepo;
    public PurchaseOrderItemServiceImpl(PurchaseOrderItemRepo purchaseOrderItemRepo){
        this.purchaseOrderItemRepo=purchaseOrderItemRepo;
    }

    @Override
    @SuppressWarnings("null")
    public PurchaseOrderItem addPurchaseOrderItem(PurchaseOrderItem purchaseOrderItem) {
        return purchaseOrderItemRepo.save(purchaseOrderItem);
    }

    @Override
    public List<PurchaseOrderItem> findByPurchaseOrderItemId(Long purchaseOrderId) {
        return purchaseOrderItemRepo.findByPurchaseOrder_PurchaseOrderId(purchaseOrderId);
    }
}
