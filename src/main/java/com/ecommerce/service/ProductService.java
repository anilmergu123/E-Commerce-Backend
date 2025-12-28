package com.ecommerce.service;

import com.ecommerce.dto.request.ProductRequest;
import com.ecommerce.dto.response.ProductResponse;
import com.ecommerce.entity.Product;
import com.ecommerce.exception.ResourceNotFoundException;
import com.ecommerce.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
//@RequiredArgsConstructor -> if we add this then no need to autowire explicitly
public class ProductService {

    private final ProductRepository productRepository;

    ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public ProductResponse createProduct(ProductRequest request) {
        Product product = new Product();
        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setDescription(request.getDescription());
        product.setStock(request.getStock());
        product.setActive(true);

        Product savedProduct = productRepository.save(product);
        return mapToResponse(savedProduct);
    }

    @Cacheable(value = "products",key = "#id")
    public ProductResponse getProductById(Long id) throws ResourceNotFoundException {
        System.out.println("getting product by id: " + id);
        Optional<Product> product = productRepository.findById(id);
        if(product.isPresent() && product.get().isActive()) {
            Product fetchedProduct = product.get();
            return mapToResponse(fetchedProduct);
        }
        else {
            throw new ResourceNotFoundException("Product is not found with id" + id);
        }
    }

    public Page<ProductResponse> getAllProducts(int page,int size,String sortBy,String direction) {

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Product> productPage = productRepository.findByActiveTrue(pageable);

        return productPage.map(this::mapToResponse);
//        return productPage.map(product -> mapToResponse(product);
    }

    @CachePut(value = "products",key = "#id")
    public ProductResponse updateProduct(Long id, ProductRequest request) {
        Product product = productRepository.findById(id).get(); // get will throw execptions if id not present

        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setDescription(request.getDescription());
        product.setStock(request.getStock());

        Product updatedProduct = productRepository.save(product);
        return mapToResponse(updatedProduct);
    }


    @CacheEvict(value = "products",key = "#id")
    public void deleteProduct(Long id) {
        Product product = productRepository.findById(id).get();
        product.setActive(false);
        productRepository.save(product);
    }


    private ProductResponse mapToResponse(Product product) {
        ProductResponse productResponse = new ProductResponse();
        productResponse.setId(product.getId());
        productResponse.setName(product.getName());
        productResponse.setDescription(product.getDescription());
        productResponse.setStock(product.getStock());
        productResponse.setPrice(product.getPrice());

        return productResponse;
    }
}
