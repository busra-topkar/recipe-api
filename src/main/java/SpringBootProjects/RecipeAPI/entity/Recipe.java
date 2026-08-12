package SpringBootProjects.RecipeAPI.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Recipe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Tarif adı boş kalmamalıdır.")
    private String name;

    @NotBlank(message = "Tarif açıklaması boş kalmamalıdır.")
    @Size(min=15)
    private String description;

    @NotBlank(message = "Malzemeler boş kalmamalıdır.")
    private String ingredients;

    @Positive(message = "Hazırlama süresi 0'dan büyük olmalıdır")
    private int prepTime;
}
