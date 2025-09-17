package com.microservices.product_service.model;


import com.microservices.product_service.enums.ProductStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "\"product\"")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Product extends Auditing{
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    @NotBlank(message = "Tên sản phẩm không được để trống")
    @Size(min = 3, max = 255)
    private String name;


    @Column(length = 2000)
    @Size(max = 2000, message = "Mô tả không được vượt quá 2000 ký tự")
    private String description;

    @NotNull(message = "Giá sản phẩm không được để trống")
    @DecimalMin(value = "0.0", inclusive = false, message = "Giá phải lớn hơn 0")
    private BigDecimal price;

    private ProductStatus status;
    private Integer quantity;
    @ManyToOne
    @JoinColumn(name = "category_id")
    @NotNull(message = "Danh mục sản phẩm không được để trống")
    private Category category;
}
