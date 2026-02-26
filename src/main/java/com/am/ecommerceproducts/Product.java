package com.am.ecommerceproducts;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name="prodotti")
public class Product {

 public Product(long id, String name, String description, BigDecimal price, int quantity) {
  this.id = id;
  this.name = name;
  this.description = description;
  this.price = price;
  this.quantity = quantity;
 }

 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private long id;

 @Column(name="nome", nullable = false, length = 80)
 private String name;

 @Column(name="descrizione", nullable = false, length = 150)
 private String description;

 @Column(name="prezzo", nullable = false)
 private BigDecimal price;

 @Column(name="quantita",nullable = false)
 private int quantity;

 protected Product() {
 }

 public long getId() {
  return id;
 }

 public void setId(int id) {
  this.id = id;
 }

 public String getName() {
  return name;
 }

 public void setName(String name) {
  this.name = name;
 }

 public String getDescription () {
  return description;
 }

 public void setDescription (String descrizione) {
  this.description = description;
 }

 public BigDecimal getPrice() {
  return price;
 }

 public void setPrice(BigDecimal price) {
  this.price = price;
 }

 public int getQuantity() {
  return quantity;
 }

 public void setQuantity(int quantity) {
  this.quantity = quantity;
 }

 public LocalDate getCreationDate() {
  return creationDate;
 }

 public void setCreationDate(LocalDate creationDate) {
  this.creationDate = creationDate;
 }

 public LocalDate getUpdateDate() {
  return updateDate;
 }

 public void setUpdateDate(LocalDate updateDate) {
  this.updateDate = updateDate;
 }

 @Column(name="data_creazione", updatable = false)
 private LocalDate creationDate;

 @Column(name="data_aggiornamento")
 private LocalDate updateDate;

 @PrePersist
 public void onCreate() {
  this.setCreationDate(LocalDate.now());
  this.setUpdateDate(LocalDate.now());
 }

 @PreUpdate
 public void onUpdate() {
  this.setUpdateDate(LocalDate.now());
 }
}
