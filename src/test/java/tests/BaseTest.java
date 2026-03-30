package tests;

import extensions.TestResultsExtension;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import utils.WebDriverFactory;

import java.time.Duration;
import java.util.stream.Collectors;

public class BaseTest {

    // Инициализация логгера для текущего класса
    private static final Logger logger = LoggerFactory.getLogger(BaseTest.class);
    public WebDriver driver;
    @RegisterExtension
    public TestResultsExtension watcher = new TestResultsExtension();
    protected WebDriverWait wait;
    String url = "https://ya.ru/";

    @BeforeAll
    static void setupLogging() {
        org.slf4j.bridge.SLF4JBridgeHandler.removeHandlersForRootLogger();
        org.slf4j.bridge.SLF4JBridgeHandler.install();
    }

    protected void initDriver() {
        initDriver("chrome");
    }

    @Step("Запускаем драйвер браузера: {browser}")
    protected void initDriver(String browser) {
        // Просто вызываем фабрику
        this.driver = WebDriverFactory.createDriver(browser);
        // Инициализация ожидания
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        // Передаем созданный драйвер в вочер для скриншотов
        watcher.setDriver(this.driver);
    }

    @Step("Логинимся под пользователем: {email}")
    protected void login(String email, String password) {
        // Скрываем пароль из параметров текущего шага программно, чтобы не отображался в Allure
        Allure.getLifecycle().updateStep(step -> {
            step.setParameters(
                    step.getParameters().stream()
                            .filter(p -> !p.getName().equalsIgnoreCase("password"))
                            .collect(Collectors.toList())
            );
        });
        // Для наглядности параметров отобразим шаги принудительно
        Allure.step("Ввод почты: " + email);
        Allure.step("Ввод пароля (вообще не надо но я введу для наглядности): " + password);
        Allure.step("Нажатие кнопки 'Вход'");
    }

    @Step("Это @Step. Переходим по ссылке")
    protected void enterUrl() {

        Allure.step("это Allure.step. Переходим по ссылке: " + url);
        logger.info("это logger.info. Переходим по ссылке: " + url);
        //   log.info("это log.info. Переходим по ссылке: " + url);
        logger.debug("это log.debug. Переходим по ссылке: " + url);
        System.out.println("это System.out.println Переходим по ссылке: " + url);
        driver.get(url);
    }
}
