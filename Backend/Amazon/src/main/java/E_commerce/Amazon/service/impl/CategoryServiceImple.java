package E_commerce.Amazon.service.impl;

import E_commerce.Amazon.Exception.ResourceNotFoundException;
import E_commerce.Amazon.Repository.CategoryRepo;
import E_commerce.Amazon.dto.CategoryRequest;
import E_commerce.Amazon.dto.CategoryResponse;
import E_commerce.Amazon.entity.Category;
import E_commerce.Amazon.service.CategoryService;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.nio.file.ReadOnlyFileSystemException;
import java.util.List;
import java.util.concurrent.Callable;

@Service
@RequiredArgsConstructor
public class CategoryServiceImple implements CategoryService {

    private final CategoryRepo categoryrepo;


    @Override
    public CategoryResponse createCategory(CategoryRequest request) {
        Category category = Category.builder().
                name(request.getName())
                .description(request.getDescription())
                .build();

        Category saved = categoryrepo.save(category);
        return CategoryResponse.builder()
                .name(saved.getName())
                .description(saved.getDescription())
                .id(saved.getId())
                .build();

    }

    @Override
    public List<CategoryResponse> getAllProducts() {
        List<Category> categories = categoryrepo.findAll();

        return categories.stream()
                .map(category -> CategoryResponse.builder()
                        .id(category.getId()).
                        name(category.getName()).
                        description(category.getDescription()).
                        build())
                .toList();
    }

    @Override
    public CategoryResponse getProductById(Long id) {
        Category category = categoryrepo.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Product not found"));

        return CategoryResponse.builder()
                .id(category.getId())
                .name(category.getName())
                .description(category.getDescription())
                .build();

    }

    @Override
    public CategoryResponse updateProduct(CategoryRequest request, Long id) {
        Category category = categoryrepo.findById(id)
                .orElseThrow(() ->new ResourceNotFoundException("Product not found to upddate"));

        category.setName(request.getName());
        category.setDescription(request.getDescription());


        Category saved = categoryrepo.save(category);
        return CategoryResponse.builder()
                .id(saved.getId())
                .name(saved.getName())
                .description(saved.getDescription())
                .build();

    }

    @Override
    public void deleteProduct(Long id) {
        Category cate = categoryrepo.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Not found"));

        categoryrepo.delete(cate);


    }
}

