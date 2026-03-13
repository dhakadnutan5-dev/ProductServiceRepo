package com.product.userproductservice.service;

import com.product.userproductservice.Repository.ProductRepository;
import com.product.userproductservice.dto.ProductRequest;
import com.product.userproductservice.entity.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository repository;

    public Product create(ProductRequest request){

        Product p = new Product();
        p.setName(request.getName());
        p.setDescription(request.getDescription());
        p.setPrice(request.getPrice());

        return repository.save(p);
    }

    public List<Product> list(){
        return repository.findByDeletedFalse();
    }

    public Product update(Long id, ProductRequest request){

        Product p = repository.findById(id).orElseThrow();

        p.setName(request.getName());
        p.setDescription(request.getDescription());
        p.setPrice(request.getPrice());

        return repository.save(p);
    }

    public void softDelete(Long id){

        Product p = repository.findById(id).orElseThrow();
        p.setDeleted(true);

        repository.save(p);
    }
}
