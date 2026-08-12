package SpringBootProjects.RecipeAPI.service;

import SpringBootProjects.RecipeAPI.dto.RecipeRequest;
import SpringBootProjects.RecipeAPI.dto.RecipeResponse;
import SpringBootProjects.RecipeAPI.entity.Recipe;
import SpringBootProjects.RecipeAPI.exception.RecipeNotFoundException;
import SpringBootProjects.RecipeAPI.mapstruct.RecipeMapper;
import SpringBootProjects.RecipeAPI.repository.RecipeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecipeService {

    @Autowired
    RecipeRepository recipeRepository;
    @Autowired
    RecipeMapper recipeMapper;

    public List<RecipeResponse> getAllRecipe(){
        List<Recipe>recipes=recipeRepository.findAll();
        return recipeMapper.toDTO(recipes);
    }
    public RecipeResponse getRecipeById(Long id){
        Recipe recipe=recipeRepository.findById(id)
                .orElseThrow(()-> new RecipeNotFoundException("Tarif bulunamadı"));
        return recipeMapper.toDTO(recipe);
            }

    public RecipeResponse saveRecipe(RecipeRequest recipeRequest) {
        Recipe recipe = recipeMapper.toEntity(recipeRequest);
        Recipe savedRecipe = recipeRepository.save(recipe);
        return recipeMapper.toDTO(savedRecipe);
    }
    public RecipeResponse updateRecipe(Long id, RecipeRequest recipeRequest){
        Recipe recipe=recipeMapper.toEntity(recipeRequest);
        Recipe existingRecipe=recipeRepository.findById(id).orElseThrow(()-> new RecipeNotFoundException("Tarif Bulunamadı"));
        existingRecipe.setDescription(recipe.getDescription());
        existingRecipe.setName(recipe.getName());
        existingRecipe.setIngredients(recipe.getIngredients());
        existingRecipe.setPrepTime(recipe.getPrepTime());

        Recipe updatedRecipe=recipeRepository.save(existingRecipe);
        return recipeMapper.toDTO(updatedRecipe);

    }
    public void deleteRecipe(Long id){
        if(!recipeRepository.existsById(id))throw new RecipeNotFoundException("Tarif bulunamadı");
        recipeRepository.deleteById(id);
    }


}

