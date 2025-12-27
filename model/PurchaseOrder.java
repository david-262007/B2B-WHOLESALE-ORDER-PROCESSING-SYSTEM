package com.examly.springapp.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class PurchaseOrder {
  @Id
  @GeneratedValue(strategy=GenerationType.IDENTITY)
   private Long purchaseOrderId;
   private String orderNumber;
   private String status;
   @ManyToOne
   private Supplier supplier;
   public Long getPurchaseOrderId(){
     return purchaseOrderId;
   }
   public void setPurchaseOrderId(Long purchaseOrderId){
    this.purchaseOrderId=purchaseOrderId;
   }
   public String getOrderNumber(){
     return orderNumber;
   }
   public void setOrderNumber(String orderNumber){
    this.orderNumber=orderNumber;
   }
   public String getStatus(){
    return status;
   }
   public void setStatus(String status){
    this.status=status;
   }
   public Supplier getSupplier(){
     return supplier;
   }
   public void setSupplier(Supplier supplier){
    this.supplier=supplier;
   }
}
