package com.example.physicalmusicstore.app.product.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.physicalmusicstore.app.product.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    @Override
    @Query(
        value = """
                SELECT p
                FROM Product p
                JOIN FETCH p.category
                WHERE p.active = true 
            """,
        countQuery = """
                SELECT COUNT(p)
                FROM Product p
                WHERE p.active = true
            """
    )
    Page<Product> findAll(Pageable pageable);
    
    @Query(
        value = """
                SELECT p
                FROM Product p
                JOIN FETCH p.category c
                WHERE c.id = :id AND p.active = true
            """,
        countQuery = """
                SELECT COUNT(p)
                FROM Product p
                WHERE p.category.id = :id AND p.active = true
            """
        )
    Page<Product> findAllByCategoryId(
        @Param("id") Long id,
        Pageable pageable
    );
}
