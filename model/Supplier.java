package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Supplier {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long supplierId;
    private String supplierName;
    private String email;
    public Long getSupplierId(){
        return supplierId;
    }
    public void setSupplierId(Long supplierId){
       this.supplierId=supplierId;
    }
    public String getSupplierName(){
        return supplierName;
    }
    public void setSupplierName(String supplierName){
        this.supplierName=supplierName;
    }
    public String getEmail(){
        return email;
    }
    public void setEmail(String email){
     this.email=email;
    }
}
