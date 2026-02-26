package com.am.ecommerceproducts;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
 //@Query(value = "SELECT * FROM prodotti WHERE nome = ?1", nativeQuery = true)
 //Product findByName(String nome);
 Optional<Product> findByName(String name);
 boolean existsByName(String name);
 List<Product> findByPriceLessThan(BigDecimal prezzo);
 @Query
 Long deleteById(long id);
 Long countByQuantity(int quantity);
 Long countAllBy(String field);
 @Query (value = "SELECT AVG(prezzo) FROM prodotti", nativeQuery = true)
 BigDecimal getPricesMean();
}
