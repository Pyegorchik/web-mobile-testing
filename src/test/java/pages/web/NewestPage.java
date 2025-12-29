package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object для страницы Newest
 */
public class NewestPage {
    
    private WebDriver driver;
    private WebDriverWait wait;
    
    // Локаторы
    private By pageTitle = By.xpath("//span[contains(text(),'New Links')]");
    private By newsItems = By.className("athing");
    private By moreLink = By.className("morelink");
    
    public NewestPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    
    /**
     * Получение заголовка страницы из URL
     */
    public String getPageTitle() {
        return driver.getTitle();
    }
    
    /**
     * Проверка URL страницы
     */
    public boolean isOnNewestPage() {
        return driver.getCurrentUrl().contains("/newest");
    }
    
    /**
     * Получение списка новостей
     */
    public List<WebElement> getNewsItems() {
        return driver.findElements(newsItems);
    }
    
    /**
     * Получение количества новостей
     */
    public int getNewsCount() {
        return getNewsItems().size();
    }
    
    /**
     * Проверка наличия кнопки "More"
     */
    public boolean hasMoreButton() {
        try {
            return driver.findElement(moreLink).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Получение текущего URL
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}