package pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object для главного экрана приложения Wikipedia
 */
public class WikipediaMainScreen {
    
    private AndroidDriver driver;
    private WebDriverWait wait;
    
    // Локаторы элементов
    // Используем разные стратегии поиска для надежности
    private String mainFrameId =  "org.wikipedia.alpha:id/fragment_main_coordinator";
    private String searchContainerId = "org.wikipedia.alpha:id/search_container";
    private String skipButtonId = "org.wikipedia.alpha:id/fragment_onboarding_skip_button";
    private String searchText = "Search Wikipedia";
    
    public WikipediaMainScreen(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    
    /**
     * Пропустить онбординг если он появляется
     */
    public void skipOnboardingIfPresent() {
        try {
            WebElement skipButton = driver.findElement(AppiumBy.id(skipButtonId));
            if (skipButton.isDisplayed()) {
                skipButton.click();
                Thread.sleep(1000);
            }
        } catch (Exception e) {
            // Онбординг не появился или уже был пропущен
            System.out.println("Onboarding screen not present or already skipped");
        }
    }
    
    /**
     * Проверка отображения главного экрана
     */
    public boolean isMainScreenDisplayed() {
        try {
            WebElement mainContainer = wait.until(
                ExpectedConditions.presenceOfElementLocated(AppiumBy.id(mainFrameId))
            );
            return mainContainer.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Клик по полю поиска
     */
    public WikipediaSearchScreen clickSearchField() {
        try {
            WebElement searchContainer = wait.until(
                ExpectedConditions.elementToBeClickable(AppiumBy.id(searchContainerId))
            );
            searchContainer.click();
            return new WikipediaSearchScreen(driver);
        } catch (Exception e) {
            // Альтернативная попытка через текст
            WebElement searchByText = driver.findElement(
                AppiumBy.androidUIAutomator("new UiSelector().textContains(\"Search\")")
            );
            searchByText.click();
            return new WikipediaSearchScreen(driver);
        }
    }
    
    /**
     * Получение текста из поля поиска
     */
public String getSearchFieldText() {
    try {
        WebElement searchContainer = driver.findElement(AppiumBy.id(searchContainerId));
       
        WebElement textView = searchContainer.findElement(AppiumBy.className("android.widget.TextView"));
        System.out.println("searchFieldText: " + textView.getText());
        return textView.getText();
    } catch (Exception e) {
        return "";
    }
}
}
