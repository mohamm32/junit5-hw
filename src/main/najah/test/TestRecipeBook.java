package main.najah.test;

import main.najah.code.Recipe;
import main.najah.code.RecipeBook;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

public class TestRecipeBook {

    RecipeBook recipeBook;

    @BeforeEach
    void setup() {
        recipeBook = new RecipeBook();
    }

    @Test
    @DisplayName("add valid recipe")
    void testAddRecipe() {
        Recipe recipe = new Recipe();
        recipe.setName("cake");
        assertEquals(true, recipeBook.addRecipe(recipe));
    }

    @Test
    @DisplayName("add duplicate recipe")
    void testAddDuplicateRecipe() {
        Recipe recipe = new Recipe();
        recipe.setName("cake");
        recipeBook.addRecipe(recipe);

        Recipe anotherRecipe = new Recipe();
        anotherRecipe.setName("cake");

        assertEquals(false, recipeBook.addRecipe(anotherRecipe));
    }

    @Test
    @Timeout(1)
    void testTimeout() {
        recipeBook.getRecipes();
    }
}