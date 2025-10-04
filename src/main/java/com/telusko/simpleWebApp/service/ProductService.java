package com.telusko.simpleWebApp.service;

import com.telusko.simpleWebApp.model.Product;
import com.telusko.simpleWebApp.repository.ProductRepo;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PutMapping;

import java.util.List;


@Getter
@Service

public class ProductService {

    @Autowired
    ProductRepo repo;

//    List<Product> products = new ArrayList<>(Arrays.asList(new Product(101, "Iphone", 5000),
//            new Product(102, "canon Camera", 7000),
//            new Product(103, "Share Mic", 10000)));

    public List<Product> getProduct(){
        return repo.findAll();
    }

    // get menthod use here
    public Product getProductById(int prodId) {
        return repo.findById(prodId).orElse(new Product());
    }

    // put method use here
    public void addProduct(Product prod) {
        repo.save(prod);
    }

    // update method use here if the data is it update if data is not there then it create
    public void updateProduct(Product prod) {
       repo.save(prod);

    }

    // delete method use here
    public void deleteProduct(int prodId) {
        repo.deleteById(prodId);
    }
}
