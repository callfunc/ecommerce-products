package com.am.ecommerceproducts;

import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService {
 private ProductRepository productRepository;

 public ProductServiceImpl(ProductRepository productRepository) {
  this.productRepository = productRepository;
 }

 public List<Product> getAllProducts() {
  return this.productRepository.findAll();
 }

 public Optional<Product> getProductById(long id) {
  if (!this.productRepository.existsById(id)) {
   throw new ProductNotFoundException("Il prodotto con id " + id + " non è stato trovato");
  }
  return this.productRepository.findById(id);
 }

 @Transactional()
 public Product createProduct(Product product) {
  if (product.getName().isEmpty())
   throw new InvalidProductException("Nome Prodotto mancante");
  if (product.getDescription().isEmpty())
   throw new InvalidProductException("Descrizione prodotto mancante");
  if (product.getPrice().doubleValue() == 0) {
   throw new InvalidProductException("Prezzo prodotto mancante");
  }
  if (product.getQuantity() <= 0) {
   throw new InvalidProductException("Quantità prodotto mancante");
  }
  return this.productRepository.save(product);
 }

 /*
  public Task updateTask(Long id, Task updatedTask) {

   Task existingTask = taskRepository.findById(id).orElse(null);

   if (existingTask == null) {
    return null;
   }

   if (updatedTask.getTitle() != null && !updatedTask.getTitle().isBlank()) {
    existingTask.setTitle(updatedTask.getTitle());
   }

   existingTask.setCompleted(updatedTask.isCompleted());

   return taskRepository.save(existingTask);
  }
 */
 @Transactional()
 public Product updateProduct(Product newProduct, long id) {
  if (!productRepository.existsById(id)) {
   throw new ProductNotFoundException("Il prodotto con id " + id + " non è stato trovato");
  }
  Product product = productRepository.findById(id).get();
  if (newProduct.getName() == "")
   throw new InvalidProductException("Nome Prodotto mancante");
  if (newProduct.getDescription() == "")
   throw new InvalidProductException("Descrizione prodotto mancante");
  if (newProduct.getPrice().doubleValue() == 0) {
   throw new InvalidProductException("Prezzo prodotto mancante");
  }
  if (newProduct.getQuantity() <= 0) {
   throw new InvalidProductException("Quantità prodotto mancante");
  }
  product.setName(newProduct.getName());
  product.setDescription(newProduct.getDescription());
  product.setPrice(newProduct.getPrice());
  product.setQuantity(newProduct.getQuantity());
  return productRepository.save(product);
 }

 public ResponseEntity<String> deleteProduct(long id) {
  long recordsAffected = 0;
  if (!productRepository.existsById(id)) {
   throw new ProductNotFoundException("Product with id " + id + " was not found");
  }
  recordsAffected = productRepository.deleteById(id);
  String response = recordsAffected != 0 ? "Product with id " + id + " was deleted" : "Product with id " + id + " was not deleted";
  return ResponseEntity.status(HttpStatus.OK).body("{\"result\":\"" + response + "\"}");
 }

 public List<Product> sortProducts(String param) {
  return productRepository.findAll(Sort.by(Sort.Direction.ASC, param));
 }

 public Optional<Product> findByName(String name) {
  if (!this.productRepository.existsByName(name)) {
   throw new ProductNotFoundException("Il prodotto con nome " + name + " non è stato trovato");
  }
  return productRepository.findByName(name);
 }

 public List<Product> findByPriceLessThan(BigDecimal price) {
  return productRepository.findByPriceLessThan(price);
 }

 public Map<String, Object> getStatistics() {
  long numProducts = productRepository.countAllBy("Id");
  long numProductsOutOfStock = productRepository.countByQuantity(0);
  BigDecimal productsMean = productRepository.getPricesMean();
  Map<String, Object> statistics = new HashMap<>() {{
   put("num_products", numProducts);
   put("num_products_out_stock", numProductsOutOfStock);
  }};
  statistics.put("products_mean", productsMean);
  return statistics;
 }
}