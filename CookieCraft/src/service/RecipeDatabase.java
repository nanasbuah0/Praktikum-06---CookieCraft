package service;

import model.Dessert;

public class RecipeDatabase implements IRecipeStorage {
    @Override
    public void saveRecipe(Dessert dessert) {
        System.out.println("📀 Saving " + dessert.getName() + " to Database...");
    }
}
