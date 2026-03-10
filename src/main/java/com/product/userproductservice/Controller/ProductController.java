package com.product.userproductservice.Controller;

import com.product.userproductservice.dto.ProductRequest;
import com.product.userproductservice.entity.Product;
import com.product.userproductservice.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public Product create(@RequestBody ProductRequest request){
        return productService.create(request);
    }

    @GetMapping
    public List<Product> list(){
        return productService.list();
    }

    @PutMapping("/{id}")
    public Product update(@PathVariable Long id,
                          @RequestBody ProductRequest request){

        return productService.update(id,request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        productService.softDelete(id);
    }
}
