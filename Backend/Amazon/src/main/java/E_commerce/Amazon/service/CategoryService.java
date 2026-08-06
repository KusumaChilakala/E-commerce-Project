package E_commerce.Amazon.service;

import E_commerce.Amazon.dto.CategoryRequest;
import E_commerce.Amazon.dto.CategoryResponse;

import java.util.List;

public interface CategoryService {
    CategoryResponse createCategory(CategoryRequest request);

    List<CategoryResponse> getAllProducts();

    CategoryResponse getProductById(Long id);

    CategoryResponse updateProduct(CategoryRequest request, Long id);

    void deleteProduct(Long id);
}
