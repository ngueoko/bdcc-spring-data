package org.ngueoko.bdccspringdata.web;


import org.ngueoko.bdccspringdata.entities.Product;
import org.ngueoko.bdccspringdata.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ProductRestController {
    @Autowired
    private final  ProductRepository productRepository;

    public ProductRestController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping("/products")
    public List<Product> allProducts(){
       return productRepository.findAll();
   }
   @GetMapping("products/{id}")
    public Product findById(@PathVariable Long id){
        return productRepository.findById(id).orElseThrow(
                ()-> new RuntimeException("products not Find ")
        );
   }

    @DeleteMapping("products/{id}")
    public void delete(@PathVariable Long id){
        productRepository.deleteById(id);
    }

    @PostMapping(value = "/products", consumes = "application/json")
    public Product save(@RequestBody Product product){
        return productRepository.save(product);
    }

    @PutMapping (value = "/products", consumes = "application/json")
    public Product update(@RequestBody Product product){
        return productRepository.save(product);
    }

    @GetMapping("/find/products")
    public List<Product> findByNameKeyWord(@RequestParam(name="kw",defaultValue = "")String nameKw){
        return productRepository.findByNameContains(nameKw);
    }


}
