package model;

public class Cake extends Dessert {
    public Cake(String name, String ingredients) {
        super(name, ingredients);
    }

    @Override
    public void displayRecipe() {
        System.out.println("🍰 Cake Recipe: " + name);
        System.out.println("Ingredients: " + ingredients);
    }
}
