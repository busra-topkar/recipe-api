package SpringBootProjects.RecipeAPI.mapstruct;

import SpringBootProjects.RecipeAPI.dto.RecipeRequest;
import SpringBootProjects.RecipeAPI.dto.RecipeResponse;
import SpringBootProjects.RecipeAPI.entity.Recipe;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface RecipeMapper {
    RecipeResponse toDTO(Recipe recipe);
    Recipe toEntity(RecipeRequest request);
    List<RecipeResponse>toDTO(List<Recipe>recipes);

}
