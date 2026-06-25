package com.piyushmangave.backendproject.repositories;

import com.piyushmangave.backendproject.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long>
{
    @Override
    Product save(Product product);

    @Override
    void delete(Product product);

    @Override
    List<Product> findAll();

    Optional<Product> findById(Long id);
}
