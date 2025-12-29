package pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Collections;

/**
 * Page Object для экрана статьи Wikipedia
 */
public class WikipediaArticleScreen {
    
    private AndroidDriver driver;
    private WebDriverWait wait;
    
    // Локаторы
    private String articleTitleId = "org.wikipedia.alpha:id/pics";
    private String articleContentId = "org.wikipedia.alpha:id/page_contents_container";
    private String toolbarId = "org.wikipedia.alpha:id/page_toolbar";
    
    public WikipediaArticleScreen(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }
    
    /**
     * Получение заголовка статьи
     */
    public String getArticleTitle() {
        try {
            //wait.until(
            //   ExpectedConditions.presenceOfElementLocated(AppiumBy.id(articleTitleId))
            //);
            WebElement titleElement = driver.findElement(AppiumBy.xpath("//android.view.View[@resource-id='pcs']//android.widget.TextView[1]"));
            return titleElement.getText();
        } catch (Exception e) {
            // Альтернативный способ через xpath
            try {
              WebElement title = driver.findElement(
                    AppiumBy.xpath("//android.widget.TextView[contains(@resource-id, 'page_title')]")
                ); 
              return title.getText();
            } catch (Exception ex) {
                return "";
            }
        }
    }
    
    /**
     * Проверка отображения статьи
     */
    public boolean isArticleDisplayed() {
    try {
        // Закрываем окно, если появилось
        try {
            driver.findElement(AppiumBy.id("org.wikipedia.alpha:id/closeButton")).click();
        } catch (Exception e) {
            // Ничего не делаем, если кнопки нет
        }
        
        // Проверяем статью
        WebElement content = wait.until(
            ExpectedConditions.presenceOfElementLocated(AppiumBy.id(articleContentId))
        );
        return content.isDisplayed();
    } catch (Exception e) {
        return false;
    }
    }   
    /**
     * Прокрутка страницы вниз
     */
    public void scrollDown() {
        try {
            Dimension size = driver.manage().window().getSize();
            int startX = size.getWidth() / 2;
            int startY = (int) (size.getHeight() * 0.8);
            int endY = (int) (size.getHeight() * 0.2);
            
            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence scroll = new Sequence(finger, 0);
            
            scroll.addAction(finger.createPointerMove(Duration.ZERO, 
                PointerInput.Origin.viewport(), startX, startY));
            scroll.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            scroll.addAction(finger.createPointerMove(Duration.ofMillis(1000), 
                PointerInput.Origin.viewport(), startX, endY));
            scroll.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            
            driver.perform(Collections.singletonList(scroll));
            Thread.sleep(500);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Прокрутка страницы вверх
     */
    public void scrollUp() {
        try {
            Dimension size = driver.manage().window().getSize();
            int startX = size.getWidth() / 2;
            int startY = (int) (size.getHeight() * 0.2);
            int endY = (int) (size.getHeight() * 0.8);
            
            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence scroll = new Sequence(finger, 0);
            
            scroll.addAction(finger.createPointerMove(Duration.ZERO, 
                PointerInput.Origin.viewport(), startX, startY));
            scroll.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            scroll.addAction(finger.createPointerMove(Duration.ofMillis(1000), 
                PointerInput.Origin.viewport(), startX, endY));
            scroll.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            
            driver.perform(Collections.singletonList(scroll));
            Thread.sleep(500);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Поиск элемента на странице статьи
     */
    public boolean isElementVisibleInArticle(String text) {
        try {
            WebElement element = driver.findElement(
                AppiumBy.androidUIAutomator(
                    "new UiSelector().textContains(\"" + text + "\")"
                )
            );
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Множественная прокрутка до появления элемента
     */
    public boolean scrollToElement(String text, int maxScrolls) {
        for (int i = 0; i < maxScrolls; i++) {
            if (isElementVisibleInArticle(text)) {
                return true;
            }
            scrollDown();
        }
        return false;
    }
    
    /**
     * Проверка наличия toolbar
     */
    public boolean isToolbarDisplayed() {
        try {
            WebElement toolbar = driver.findElement(AppiumBy.id(toolbarId));
            return toolbar.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
