package main;

import manager.RecipeManager;
import model.Cookie;
import model.Cake;
import recipe.LocalRecipe;
import recipe.CloudRecipe;
import service.RecipeDatabase;
import service.RecipeFileStorage;
import service.IRecipeStorage;

public class CookieCraftApp {
    public static void main(String[] args) {
        System.out.println("🍪 Welcome to CookieCraft Dessert Recipe App 🍰\n");

        // Membuat objek resep
        Cookie cookie = new Cookie("Chocolate Chip Cookies", "Flour, Butter, Sugar, Chocolate Chips");
        Cake cake = new Cake("Red Velvet Cake", "Flour, Cocoa, Cream Cheese");

        // Simpan ke Database (DIP)
        IRecipeStorage dbStorage = new RecipeDatabase();
        RecipeManager dbManager = new RecipeManager(dbStorage);
        dbManager.addRecipe(cookie);
        dbManager.addRecipe(cake);

        // Simpan ke File Lokal (DIP)
        IRecipeStorage fileStorage = new RecipeFileStorage();
        RecipeManager fileManager = new RecipeManager(fileStorage);
        fileManager.addRecipe(cake);

        // ISP: Resep lokal & cloud
        LocalRecipe localRecipe = new LocalRecipe();
        localRecipe.saveToFile();
        localRecipe.printRecipe();

        CloudRecipe cloudRecipe = new CloudRecipe();
        cloudRecipe.uploadToCloud();
        cloudRecipe.shareToSocialMedia();

        System.out.println("\n✨ All processes completed successfully!");
    }
}
