package recipe;

import service.ILocalSave;
import service.IPrintable;

public class LocalRecipe implements ILocalSave, IPrintable {
    @Override
    public void saveToFile() {
        System.out.println("📂 Recipe saved locally.");
    }

    @Override
    public void printRecipe() {
        System.out.println("🖨️ Printing recipe for baking day!");
    }
}
