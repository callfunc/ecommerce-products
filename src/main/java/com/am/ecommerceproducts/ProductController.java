package com.am.ecommerceproducts;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/prodotti")
public class ProductController {
 private ProductServiceImpl productService;

 @Autowired
 public ProductController(ProductServiceImpl productService) {
  this.productService = productService;
 }

 @GetMapping
 public List<Product> getProducts() {
  return productService.getAllProducts();
 }

 @GetMapping("/{id}")
 public Optional<Product> getProduct(@PathVariable long id) {
  return productService.getProductById(id);
 }

 @PostMapping
 public ResponseEntity<Product> createProduct(@RequestBody Product newProduct) {
  if (newProduct.getName() == "")
   throw new InvalidProductException("Nome Prodotto mancante");
  if (newProduct.getDescription() == "")
   throw new InvalidProductException("Descrizione prodotto mancante");
  if (newProduct.getPrice().doubleValue() == 0) {
   throw new InvalidProductException("Prezzo prodotto mancante");
  }
  if (newProduct.getQuantity() <=0) {
   throw new InvalidProductException("Quantità prodotto mancante");
  }
  //return ResponseEntity.status(HttpStatus.CREATED).body(newTask);
  return ResponseEntity.status(HttpStatus.OK).body(productService.createProduct(newProduct));
 }

 @PutMapping("/{id}")
 public Product updateProduct(@PathVariable long id, @RequestBody Product newProduct) {
  return productService.updateProduct(newProduct, id);
 }

 @DeleteMapping("/{id}")
 public ResponseEntity<String> deleteProduct(@PathVariable long id) {
  return productService.deleteProduct(id);
 }

 @GetMapping("/nome/{name}")
 public Optional<Product> findByName(@PathVariable String name) {
  return productService.findByName(name);
 }

 @GetMapping("/prezzo-minore-di/{price}")
 public List<Product> findByPriceLessThan(@PathVariable BigDecimal price) {
  return productService.findByPriceLessThan(price);
 }

 @GetMapping("/statistiche")
  public Map<String, Object> getProductStatistics() {
   System.out.println("In getStatistics");
   return productService.getStatistics();
  }
}
