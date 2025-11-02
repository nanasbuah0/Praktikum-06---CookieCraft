package recipe;

import service.ICloudUpload;
import service.IShareable;

public class CloudRecipe implements ICloudUpload, IShareable {
    @Override
    public void uploadToCloud() {
        System.out.println("☁️ Uploading recipe to cloud...");
    }

    @Override
    public void shareToSocialMedia() {
        System.out.println("💌 Sharing recipe on Instagram!");
    }
}
