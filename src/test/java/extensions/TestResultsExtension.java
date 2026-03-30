package extensions;

import io.qameta.allure.Attachment;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestWatcher;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class TestResultsExtension implements TestWatcher {

    private WebDriver driver;

    // Метод для передачи драйвера из теста в расширение
    public void setDriver(WebDriver driver) {
        this.driver = driver;
    }

    @Override
    public void testFailed(ExtensionContext context, Throwable cause) {
        if (driver != null) {
            saveScreenshot();
            // Закрываем браузер ПОСЛЕ скриншота
            driver.quit();
        }
    }

    @Override
    public void testSuccessful(ExtensionContext context) {
        if (driver != null) {
            driver.quit();
        }
    }

    @Attachment(value = "Скриншот при падении", type = "image/png")
    public byte[] saveScreenshot() {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }
}