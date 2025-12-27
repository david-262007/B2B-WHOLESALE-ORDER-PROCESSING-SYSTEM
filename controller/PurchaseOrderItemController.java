package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.PurchaseOrderItem;
import com.examly.springapp.service.PurchaseOrderItemService;

@RestController
@RequestMapping("/api/purchase-order-items")
public class PurchaseOrderItemController {

    private final PurchaseOrderItemService purchaseOrderItemService;

    public PurchaseOrderItemController(PurchaseOrderItemService purchaseOrderItemService) {
        this.purchaseOrderItemService = purchaseOrderItemService;
    }

    // Add a purchase order item
    @PostMapping
    public ResponseEntity<PurchaseOrderItem> addPurchaseOrderItem(@RequestBody PurchaseOrderItem purchaseOrderItem) {
        PurchaseOrderItem savedItem = purchaseOrderItemService.addPurchaseOrderItem(purchaseOrderItem);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedItem);
    }

    // Get all items by purchase order ID
    @GetMapping("/order/{orderId}")
    public ResponseEntity<List<PurchaseOrderItem>> getItemsByPurchaseOrderId(@PathVariable Long orderId) {
        List<PurchaseOrderItem> items = purchaseOrderItemService.findByPurchaseOrderItemId(orderId);
        return ResponseEntity.ok(items);
    }
}
