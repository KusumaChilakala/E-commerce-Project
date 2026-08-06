package E_commerce.Amazon.dto;

//import lombok.Builder;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CategoryRequest {
    @NotBlank(message = "Name must be given")
    private String name;
    @NotBlank(message = "description is required")
    private String description;
}
