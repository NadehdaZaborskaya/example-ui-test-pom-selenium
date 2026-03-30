package utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

import java.time.Duration;

public class WebDriverFactory {

    public static WebDriver createDriver(String browserName) {
        WebDriver driver;
        String os = System.getProperty("os.name").toLowerCase();

        switch (browserName.toLowerCase()) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver();
                System.out.println("Запуск проверок на chrome");
                break;
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver();
                System.out.println("Запуск проверок на firefox");
                break;
            case "default-native":
                if (os.contains("win")) {
                    System.setProperty("webdriver.edge.driver", "C:/Program Files/edgedriver_win64_v146.0.3856.78/msedgedriver.exe");
                    driver = new EdgeDriver();
                    System.out.println("Запуск Edge на Windows");
                } else if (os.contains("mac")) {
                    // Safari не требует setup через WebDriverManager
                    driver = new SafariDriver();
                    System.out.println("Запуск Safari на Mac");
                } else {
                    // Дефолт для Linux или других систем
                    WebDriverManager.chromedriver().setup();
                    driver = new ChromeDriver();
                }
                break;
            default:
                throw new RuntimeException("Браузер не поддерживается: " + browserName);
        }

        // Базовые настройки для любого созданного драйвера
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        return driver;
    }
}