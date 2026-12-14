package com.example.physicalmusicstore.app.product.entity;

import java.math.BigDecimal;

import com.example.physicalmusicstore.app.category.entity.Category;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity 
@Table(name="products")
public class Product {
    
    @Id 
    @GeneratedValue (strategy=GenerationType.IDENTITY)
    private Long id;
    
    private String name;
    
    private String artist;

    private BigDecimal price;

    @Column(columnDefinition = "TEXT")
    private String description;

    private Integer stock;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="category_id", referencedColumnName="id")
    private Category category;

    @Column(name="image_url")
    private String imageUrl;

    private Boolean active;

    public Product() {}

    public Product(
        Long id,
        String name,
        String artist,
        BigDecimal price,
        String description,
        Integer stock,
        Category category,
        String imageUrl,
        Boolean active
    ) {
        this.id = id;
        this.name = name;
        this.artist = artist;
        this.price = price;
        this.description = description;
        this.stock = stock;
        this.category = category;
        this.imageUrl = imageUrl;
        this.active = active;
    }

    public Long getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getArtist() {
        return this.artist;
    }
    
    public void setArtist(String artist) {
        this.artist = artist;
    }

    public BigDecimal getPrice() {
        return this.price;
    }
    
    public void setPrice(BigDecimal price) {
        this.price = price;
    }    
    
    public String getDescription() {
        return this.description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getStock() {
        return this.stock;
    }
    
    public void setStock(Integer stock) {
        this.stock = stock;
    }
    
    public Category getCategory() {
        return this.category;
    }
    
    public void setCategory(Category category) {
        this.category = category;
    }
    
    public String getImageUrl() {
        return this.imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
    
    public Boolean getActive() {
        return this.active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }
}
