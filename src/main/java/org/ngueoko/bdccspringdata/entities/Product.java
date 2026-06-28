package org.ngueoko.bdccspringdata.entities;

import jakarta.persistence.*;
import jdk.jfr.DataAmount;
import lombok.*;


@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="PRODUCTS")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String name;
    private double price;
    private double quantity;

}
