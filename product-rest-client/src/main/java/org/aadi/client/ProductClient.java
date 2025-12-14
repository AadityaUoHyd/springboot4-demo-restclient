package org.aadi.client;

import org.aadi.dto.Product;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
import org.springframework.web.service.annotation.PostExchange;

import java.util.List;

@HttpExchange("http://localhost:9090/products")
public interface ProductClient {

    @PostExchange
    List<Product> addNewProduct(@RequestBody List<Product> products);

    @GetExchange
    List<Product> getAllProducts();

    @GetExchange("/{category}")
    List<Product> getProductsByCategory(@PathVariable String category);
}
