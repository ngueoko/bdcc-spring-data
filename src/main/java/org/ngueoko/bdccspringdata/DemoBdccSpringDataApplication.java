package org.ngueoko.bdccspringdata;

import org.ngueoko.bdccspringdata.entities.Product;
import org.ngueoko.bdccspringdata.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DemoBdccSpringDataApplication  {
    @Autowired
    ProductRepository productRepository;

    public static void main(String[] args) {
        SpringApplication.run(DemoBdccSpringDataApplication.class, args);
    }
    @Bean
    CommandLineRunner start(){
        return args->{
            Product product1= Product.builder().name("HP").quantity(12).price(225.0).build();
            Product product2= Product.builder().name("Magazine").quantity(12).price(0.5).build();
            Product product3= Product.builder().name("Sac de riz").quantity(120).price(50).build();
            productRepository.save(product1);
            productRepository.save(product2);
            productRepository.save(product3);
            productRepository.findAll().stream().forEach(System.out::println);
        };
    }


}
