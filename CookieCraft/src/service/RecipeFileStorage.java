package service;

import model.Dessert;

public class RecipeFileStorage implements IRecipeStorage {
    @Override
    public void saveRecipe(Dessert dessert) {
        System.out.println("💾 Saving " + dessert.getName() + " to Local File...");
    }
}
