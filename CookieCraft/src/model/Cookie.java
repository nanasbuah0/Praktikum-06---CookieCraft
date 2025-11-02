package model;

public class Cookie extends Dessert {
    public Cookie(String name, String ingredients) {
        super(name, ingredients);
    }

    @Override
    public void displayRecipe() {
        System.out.println("🍪 Cookie Recipe: " + name);
        System.out.println("Ingredients: " + ingredients);
    }
}
