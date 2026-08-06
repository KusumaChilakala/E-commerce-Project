package E_commerce.Amazon.service.impl;
//package E_commerce.service.impl;

import E_commerce.Amazon.Exception.ResourceNotFoundException;
import E_commerce.Amazon.Repository.CategoryRepo;
import E_commerce.Amazon.dto.ProductRequest;
import E_commerce.Amazon.dto.ProductResponse;
import E_commerce.Amazon.entity.Category;
import E_commerce.Amazon.entity.Product;
import E_commerce.Amazon.Repository.ProductRepo;
import E_commerce.Amazon.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductServiceImple implements ProductService {

    private final ProductRepo productRepository;
    private final CategoryRepo categoryRepository;


    @Override
    public ProductResponse createProduct(ProductRequest request) {

        Product product = new Product();
        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setStockQuantity(request.getStockQuantity());
        product.setImageURL(request.getImageURL());
        //product.setImageUrl(request.getImageUrl());
//        Category category= request.
        product.setCategory(category);

        Product savedProduct = productRepository.save(product);




        return ProductResponse.builder()
                .id(savedProduct.getId())
                .name(savedProduct.getName())
                .description(savedProduct.getDescription())
                .price(savedProduct.getPrice())
                .stockQuantity(savedProduct.getStockQuantity())
                .categoryId(savedProduct.getCategory().getId())
                .categoryName(savedProduct.getCategory().getName())
                .imageURL(savedProduct.getImageURL())
                .build();
    }
    @Override
    public ProductResponse getProductById(Long id) {
        Product prod = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        return ProductResponse.builder()
                .id(prod.getId())
                .name(prod.getName())
                .description((prod.getDescription()))
                .price(prod.getPrice())
                .stockQuantity((prod.getStockQuantity()))
                .categoryId(prod.getCategory().getId())
                .categoryName(prod.getCategory().getName())
                .imageURL(prod.getImageURL())
                .build();

    }

    @Override
    public List<ProductResponse> getAllProducts() {
        List<Product> products = productRepository.findAll();
        return products.stream()
                .map(product -> ProductResponse.builder()
                        .id(product.getId())
                        .name(product.getName())
                        .description(product.getDescription())
                        .price(product.getPrice())
                        .stockQuantity(product.getStockQuantity())
                        .imageURL(product.getImageURL())
                        .categoryId(
                                product.getCategory() != null
                                        ? product.getCategory().getId()
                                        : null
                        )
                        .categoryName(
                                product.getCategory() != null
                                        ? product.getCategory().getName()
                                        : null
                        )
                        .build())
                .toList();

    }
    @Override
    public ProductResponse updateProduct(ProductRequest req, Long id) {

        Product prod = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        Category category = categoryRepository.findById(req.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        prod.setName(req.getName());
        prod.setDescription(req.getDescription());
        prod.setPrice(req.getPrice());
        prod.setStockQuantity(req.getStockQuantity());
        prod.setCategory(category);
        prod.setImageURL(req.getImageURL());

        Product update = productRepository.save(prod);

        return ProductResponse.builder()
                .id(update.getId())
                .name(update.getName())
                .description(update.getDescription())
                .price(update.getPrice())
                .stockQuantity(update.getStockQuantity())
                .categoryId(update.getCategory().getId())
                .categoryName(update.getCategory().getName())
                .imageURL(update.getImageURL())
                .build();




    }

    @Override
    public void deleteById(Long id) {
        Product prod = productRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Product not found"));

        productRepository.delete(prod);
    }
}
