package utils;

import model.Dessert;

public class RecipeFormatter {
    public static String format(Dessert dessert) {
        return dessert.getName().toUpperCase() + " - Ingredients: " + dessert.getIngredients();
    }
}
