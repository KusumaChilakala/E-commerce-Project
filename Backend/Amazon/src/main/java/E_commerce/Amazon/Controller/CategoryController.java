package E_commerce.Amazon.Controller;

import E_commerce.Amazon.dto.CategoryRequest;
import E_commerce.Amazon.dto.CategoryResponse;
import E_commerce.Amazon.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Valid
@RestController
@RequestMapping("/api/category")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categroryService;

    @PostMapping
    public ResponseEntity<CategoryResponse> createCategory(@RequestBody CategoryRequest request) {

        return ResponseEntity.ok(
                categroryService.createCategory(request)
        );
    }

    @GetMapping
    public ResponseEntity<List<CategoryResponse>> getAllProducts() {
        return ResponseEntity.ok(
                categroryService.getAllProducts()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoryResponse> getProductById(@PathVariable Long id) {
        return ResponseEntity.ok(
                categroryService.getProductById(id)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoryResponse> updateCategory(@RequestBody CategoryRequest request, @PathVariable Long id) {
        return ResponseEntity.ok(
                categroryService.updateProduct(request, id)
        );


    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCategory(@PathVariable Long id){
        categroryService.deleteProduct(id);
        return ResponseEntity.ok("Deleted successfully");
    }
}