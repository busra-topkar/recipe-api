package SpringBootProjects.RecipeAPI.controller;
import SpringBootProjects.RecipeAPI.dto.RecipeRequest;
import SpringBootProjects.RecipeAPI.dto.RecipeResponse;
import SpringBootProjects.RecipeAPI.mapstruct.RecipeMapper;
import SpringBootProjects.RecipeAPI.service.RecipeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class RecipeController {

    @Autowired
    RecipeService recipeService;

    @GetMapping("/all")
    public List<RecipeResponse>getAllRecipe(){
        return recipeService.getAllRecipe();
    }
    @GetMapping("/recipe/{id}")
    public RecipeResponse getRecipeById(@PathVariable Long id){
        return recipeService.getRecipeById(id);
    }
    @PostMapping("add")
    public RecipeResponse saveRecipe(@Valid @RequestBody RecipeRequest recipeRequest){
        return recipeService.saveRecipe(recipeRequest);
    }
    @PutMapping("/update/{id}")
    public RecipeResponse updateRecipe(@PathVariable Long id, @Valid @RequestBody RecipeRequest recipeRequest){
        return recipeService.updateRecipe(id, recipeRequest);
    }
    @DeleteMapping("/delete/{id}")
    public String deleteRecipe(@PathVariable Long id){
        recipeService.deleteRecipe(id);
        return "Recipe silindi";
    }



}
