package manager;

import model.Dessert;
import service.IRecipeStorage;

public class RecipeManager {
    private IRecipeStorage storage;

    public RecipeManager(IRecipeStorage storage) {
        this.storage = storage;
    }

    public void addRecipe(Dessert dessert) {
        dessert.displayRecipe();
        storage.saveRecipe(dessert);
        System.out.println("✅ Recipe added successfully!\n");
    }
}
