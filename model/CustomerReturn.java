package com.examly.springapp.model;

import jakarta.persistence.Entity;

import java.time.LocalDate;

import jakarta.persistence.*;
import jakarta.persistence.Id;

@Entity
public class CustomerReturn {
  @Id
  @GeneratedValue(strategy=GenerationType.IDENTITY)
  private Long customerReturnId;
  private Integer quantity;
  private String reason;
  private LocalDate returnDate;
  
  @ManyToOne
  private Product product;
  public Long getCustomerReturnId(){
    return customerReturnId;
  }
  public void setCustomerReturnId(Long customerReturnId){
    this.customerReturnId=customerReturnId;
  }
  public Integer getQuantity(){
    return quantity;
  }
  public void setQuantity(Integer quantity){
    this.quantity=quantity;
  }
  public String getReason(){
    return reason;
  }
  public void setReason(String reason){
    this.reason=reason;
  }
  public LocalDate getReturnDate(){
     return returnDate;
  }
  public void setReturnDate(LocalDate returnDate){
    this.returnDate=returnDate;
  }
  public Product getProduct(){
    return product;
  }
  public void setProduct(Product product){
    this.product=product;
  }
}
