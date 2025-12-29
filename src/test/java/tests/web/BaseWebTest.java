package tests.web;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.time.Duration;

/**
 * Базовый класс для веб-тестов
 * Содержит общую логику инициализации и завершения WebDriver
 */
public class BaseWebTest {
    
    protected WebDriver driver;
    protected static final String BASE_URL = "https://news.ycombinator.com/";
    
    @BeforeClass
    public void setUp() {
        // Используем системный ChromeDriver (должен быть установлен в системе)
        // Для Arch Linux: sudo pacman -S chromedriver
        // Или скачайте вручную: https://googlechromelabs.github.io/chrome-for-testing/
        
        // Настройка опций Chrome
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--no-sandbox"); // Для Linux
        options.addArguments("--disable-dev-shm-usage"); // Для Linux
        
        // Инициализация драйвера
        driver = new ChromeDriver(options);
        
        // Настройка таймаутов
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
    }
    
    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
    
    /**
     * Открытие главной страницы
     */
    protected void openMainPage() {
        driver.get(BASE_URL);
    }
}