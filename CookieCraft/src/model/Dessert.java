package model;

public abstract class Dessert {
    protected String name;
    protected String ingredients;

    public Dessert(String name, String ingredients) {
        this.name = name;
        this.ingredients = ingredients;
    }

    public abstract void displayRecipe();

    public String getName() {
        return name;
    }

    public String getIngredients() {
        return ingredients;
    }
}
