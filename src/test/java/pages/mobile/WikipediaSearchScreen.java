package pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object для экрана поиска Wikipedia
 */
public class WikipediaSearchScreen {
    
    private AndroidDriver driver;
    private WebDriverWait wait;
    
    // Локаторы
    private String searchInputId = "org.wikipedia.alpha:id/search_src_text";
    private String searchResultsId = "org.wikipedia.alpha:id/search_results_list";
    private String searchCloseButtonId = "org.wikipedia.alpha:id/search_close_btn";
    
    public WikipediaSearchScreen(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    
    /**
     * Ввод текста в поле поиска
     */
    public void enterSearchQuery(String query) {
        try {
            WebElement searchInput = wait.until(
                ExpectedConditions.presenceOfElementLocated(AppiumBy.id(searchInputId))
            );
            searchInput.clear();
            searchInput.sendKeys(query);
            
            // Небольшая пауза для загрузки результатов
            Thread.sleep(2000);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Получение списка результатов поиска
     */
    public List<WebElement> getSearchResults() {
        try {
            return wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(AppiumBy.id(searchResultsId))
            );
        } catch (Exception e) {
            return List.of();
        }
    }
    
    /**
     * Получение текста первого результата
     */
    public String getFirstResultText() {
        List<WebElement> results = getSearchResults();
        System.out.println(results.get(0).getText());
        if (!results.isEmpty()) {
            return results.get(0).findElement(AppiumBy.id("org.wikipedia.alpha:id/page_list_item_title")).getText();
        }
        return "";
    }
    
    /**
     * Клик по первому результату поиска
     */
    public WikipediaArticleScreen clickFirstResult() {
        try {
            List<WebElement> results = getSearchResults();
            if (!results.isEmpty()) {
                results.get(0).click();
                Thread.sleep(2000); // Ожидание загрузки статьи
            }
            return new WikipediaArticleScreen(driver);
        } catch (Exception e) {
            e.printStackTrace();
            return new WikipediaArticleScreen(driver);
        }
    }
    
    /**
     * Клик по результату с определенным текстом
     */
    public WikipediaArticleScreen clickResultByText(String text) {
        try {
            List<WebElement> results = getSearchResults();
            for (WebElement result : results) {
                if (result.getText().toLowerCase().contains(text.toLowerCase())) {
                    result.click();
                    Thread.sleep(2000);
                    break;
                }
            }
            return new WikipediaArticleScreen(driver);
        } catch (Exception e) {
            e.printStackTrace();
            return new WikipediaArticleScreen(driver);
        }
    }
    
    /**
     * Проверка наличия результатов поиска
     */
    public boolean hasSearchResults() {
        return !getSearchResults().isEmpty();
    }
    
    /**
     * Получение количества результатов
     */
    public int getSearchResultsCount() {
        return getSearchResults().size();
    }
    
    /**
     * Очистка поля поиска
     */
    public void clearSearch() {
        try {
            WebElement closeButton = driver.findElement(AppiumBy.id(searchCloseButtonId));
            closeButton.click();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
