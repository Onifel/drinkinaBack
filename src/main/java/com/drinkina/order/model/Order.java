package com.drinkina.order.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JsonProperty("customerName")
    @Column(name = "customer_name")
    private String customerName;

    @JsonProperty("drinkName")
    @Column(name = "drink_name")
    private String drinkName;

    @JsonProperty("quantity")
    private int quantity;

    @JsonProperty("price")
    private double price;

    @JsonProperty("imageUrl")
    @Column(name = "image_url")
    private String imageUrl;

    @JsonProperty("createdAt")
    @Column(name="created_at", nullable=false)
    @JsonFormat(pattern="yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", shape = JsonFormat.Shape.STRING)
    private LocalDateTime createdAt = LocalDateTime.now();
}
