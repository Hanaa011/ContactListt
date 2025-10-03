package utilis;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

public class CaptureScreenshot {

    public static String takeScreenshot(WebDriver driver, String screenshotName) {
        try {
            String timeStamp = new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss").format(new Date());
            String fileName = screenshotName + "_" + timeStamp + ".png";
            String directory = "test-output/screenshots/";
            String filePath = directory + fileName;

            // تأكد من وجود مجلد screenshots
            Files.createDirectories(Paths.get(directory));

            // خذ السكرين شوت
            byte[] screenshotBytes = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);

            // احفظ الصورة
            try (FileOutputStream fos = new FileOutputStream(filePath)) {
                fos.write(screenshotBytes);
            }

            System.out.println("Screenshot saved: " + filePath);
            return filePath;

        } catch (IOException e) {
            System.out.println("Failed to capture screenshot: " + e.getMessage());
            return "";
        } catch (Exception e) {
            System.out.println("Error in screenshot capture: " + e.getMessage());
            return "";
        }
    }
}