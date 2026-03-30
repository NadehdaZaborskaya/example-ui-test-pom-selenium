package tests;

import io.qameta.allure.Allure;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

@DisplayName("Показательные проверки")
public class ExampleTest extends BaseTest {


    @ParameterizedTest(name = "Браузер: {0}")
    @DisplayName("Проверка в разных браузерах")
    @ValueSource(strings = {"chrome", "firefox", "default-native"}) // Запустит Chrome, firefox и нативный браузер ОС
    public void osAndBrowserPositiveTest(String browserName) {
        initDriver(browserName);
        driver.get(url);
        // Имитируем падение для проверки скриншота в каждом браузере
        assertTrue(true, "Тест работает в " + browserName);
    }

    @Test
    @DisplayName("Тест упадет, скриншот в Allure отобразится")
    public void failingTest() {
        initDriver();
        driver.get("https://vidosiki.ru/pages/veb-studiya-sokol.html");
        // Специально вызываем падение для проверки
        // assert(false);
        fail("Извинити, я упал");
    }

    @Test
    @DisplayName("это @DisplayName. Логирование теста. Как отображается Allure.step, @Step, log.info, log.debug")
    public void loggingTest() {
        Allure.step("Allure.step. Инициализируем драйвер");
        initDriver();
        enterUrl();
        assertTrue(true, "Тест выполнен");
    }


    @Test
    @DisplayName("Скрытие параметра метода в отчете Аллюр (использовать для паролей)")
    public void hideParameterTest() {
        initDriver();
        driver.get(url);
        login("123@mail.ru", "SecretPassword");
        assertTrue(true, "Тест выполнен");
    }
}