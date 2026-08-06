package E_commerce.Amazon.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductRequest {
    @NotBlank(message = "Name cannot be empty")
    private String name;

    @NotBlank(message = "Description cannot be empty")
    private String description;

    @NotNull(message = "price is required")
    @Positive(message = "Price must be greater than 0")
    private BigDecimal price;

    @NotNull(message = "stock should be mentioned")
    @Min(value=0, message = "Atleast 1 should be there")
    private Integer stockQuantity;

    @NotNull(message = "CategoryId is required")
    private Long categoryId;

    private String imageURL;
}
