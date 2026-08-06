package E_commerce.Amazon.Controller;

import E_commerce.Amazon.dto.ProductRequest;
import E_commerce.Amazon.dto.ProductResponse;
import E_commerce.Amazon.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Valid
@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {


    private final ProductService productService;

    @PostMapping
    public ProductResponse createProduct(@RequestBody ProductRequest request){

        return productService.createProduct(request);
    }
    @GetMapping("/{Id}")
    public ProductResponse getProductById(@PathVariable Long Id){
        return productService.getProductById(Id);
    }
    @GetMapping
    public
    List<ProductResponse> getAllProducts(){
        return productService.getAllProducts();
    }

    @PutMapping("/{id}")
    public ProductResponse updateProduct(@RequestBody ProductRequest prod,@PathVariable Long id){
        return productService.updateProduct(prod,id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteById(@PathVariable Long id){
        productService.deleteById(id);
        return ResponseEntity.ok("Product deleted sccesfully");

    }



}
