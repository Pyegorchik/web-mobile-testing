package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object для главной страницы Hacker News
 */
public class MainPage {
    
    private WebDriver driver;
    private WebDriverWait wait;
    
    // Локаторы
    private By logo = By.xpath("//img[@src='y18.svg']");
    private By newsTitle = By.className("titleline");
    private By moreLink = By.className("morelink");
    private By topNavLinks = By.xpath("//span[@class='pagetop']//a");
    private By newLink = By.linkText("new");
    private By pastLink = By.linkText("past");
    private By commentsLink = By.linkText("comments");
    private By askLink = By.linkText("ask");
    private By showLink = By.linkText("show");
    private By jobsLink = By.linkText("jobs");
    private By storyLinks = By.cssSelector(".athing");
    private By voteButtons = By.className("votelinks");
    
    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    
    /**
     * Проверка отображения логотипа
     */
    public boolean isLogoDisplayed() {
        return driver.findElement(logo).isDisplayed();
    }
    
    /**
     * Получение заголовка страницы
     */
    public String getPageTitle() {
        return driver.getTitle();
    }
    
    /**
     * Получение списка новостей
     */
    public List<WebElement> getNewsItems() {
        return driver.findElements(newsTitle);
    }
    
    /**
     * Клик по первой новости
     */
    public void clickFirstNews() {
        wait.until(ExpectedConditions.presenceOfElementLocated(newsTitle));
        List<WebElement> news = getNewsItems();
        if (!news.isEmpty()) {
            news.get(0).findElement(By.tagName("a")).click();
        }
    }
    
    /**
     * Получение текста первой новости
     */
    public String getFirstNewsTitle() {
        List<WebElement> news = getNewsItems();
        if (!news.isEmpty()) {
            return news.get(0).getText();
        }
        return "";
    }
    
    /**
     * Клик по ссылке "more"
     */
    public void clickMoreLink() {
        wait.until(ExpectedConditions.elementToBeClickable(moreLink));
        driver.findElement(moreLink).click();
    }
    
    /**
     * Проверка наличия ссылки "more"
     */
    public boolean isMoreLinkPresent() {
        try {
            return driver.findElement(moreLink).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Переход в раздел New
     */
    public NewestPage goToNew() {
        wait.until(ExpectedConditions.elementToBeClickable(newLink));
        driver.findElement(newLink).click();
        return new NewestPage(driver);
    }
    
    /**
     * Переход в раздел Past
     */
    public void goToPast() {
        wait.until(ExpectedConditions.elementToBeClickable(pastLink));
        driver.findElement(pastLink).click();
    }
    
    /**
     * Переход в раздел Comments
     */
    public void goToComments() {
        wait.until(ExpectedConditions.elementToBeClickable(commentsLink));
        driver.findElement(commentsLink).click();
    }
    
    /**
     * Переход в раздел Ask
     */
    public void goToAsk() {
        wait.until(ExpectedConditions.elementToBeClickable(askLink));
        driver.findElement(askLink).click();
    }
    
    /**
     * Переход в раздел Show
     */
    public void goToShow() {
        wait.until(ExpectedConditions.elementToBeClickable(showLink));
        driver.findElement(showLink).click();
    }
    
    /**
     * Переход в раздел Jobs
     */
    public void goToJobs() {
        wait.until(ExpectedConditions.elementToBeClickable(jobsLink));
        driver.findElement(jobsLink).click();
    }
    
    /**
     * Получение количества новостей на странице
     */
    public int getNewsCount() {
        return getNewsItems().size();
    }
    
    /**
     * Получение всех навигационных ссылок
     */
    public List<WebElement> getNavigationLinks() {
        return driver.findElements(topNavLinks);
    }
    
    /**
     * Получение текущего URL
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}