package tests.mobile;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.mobile.WikipediaArticleScreen;
import pages.mobile.WikipediaMainScreen;
import pages.mobile.WikipediaSearchScreen;



/**
 * Тестовые сценарии для Android приложения Wikipedia
 */
public class WikipediaTests extends BaseMobileTest {
    
    private WikipediaMainScreen mainScreen;

    protected void waitFor(int seconds) {
        try {
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    @BeforeMethod
    public void setUpTest() {
        mainScreen = new WikipediaMainScreen(driver);
        
        // Пропускаем онбординг если он появляется
        mainScreen.skipOnboardingIfPresent();
        waitFor(1);
    }
    
    /**
     * Тест 1: Проверка отображения главного экрана
     */
    @Test(priority = 1, description = "Verify main screen displays correctly")
    public void testMainScreenDisplays() {
        // Проверяем, что главный экран отображается
        Assert.assertTrue(mainScreen.isMainScreenDisplayed(), 
            "Main screen should be displayed");
        
        // Проверяем наличие поля поиска
        String searchText = mainScreen.getSearchFieldText();
        Assert.assertFalse(searchText.isEmpty(), 
            "Search field should be visible with text");
    }
    
   /**
     * Тест 2: Поиск статьи и проверка открытия корректной страницы
     */
   @Test(priority = 2, description = "Search for article and verify correct page opens")
   public void testSearchArticleAndVerifyPage() {
       // Кликаем по полю поиска
       WikipediaSearchScreen searchScreen = mainScreen.clickSearchField();
       waitFor(1);
       
       // Вводим поисковый запрос
       String searchQuery = "Java";
       searchScreen.enterSearchQuery(searchQuery);
       
       // Проверяем, что появились результаты поиска
       Assert.assertTrue(searchScreen.hasSearchResults(), 
           "Search results should be displayed");
       
       int resultsCount = searchScreen.getSearchResultsCount();
       Assert.assertTrue(resultsCount > 0, 
           "Should have at least one search result");
       
       // Получаем текст первого результата
       String firstResult = searchScreen.getFirstResultText();
       Assert.assertFalse(firstResult.isEmpty(), 
           "First result should have text");
       
       // Кликаем по первому результату
       WikipediaArticleScreen articleScreen = searchScreen.clickFirstResult();
       
       // Проверяем, что статья открылась
       Assert.assertTrue(articleScreen.isArticleDisplayed(), 
           "Article should be displayed");
       
       // Проверяем заголовок статьи
       String articleTitle = articleScreen.getArticleTitle();
       Assert.assertFalse(articleTitle.isEmpty(), 
           "Article should have a title");
       
       System.out.println("Opened article: " + articleTitle);
   }
   
   /**
    * Тест 3: Проверка заголовка открытой статьи
    */
   @Test(priority = 3, description = "Verify article title after opening")
   public void testArticleTitleVerification() {
       // Открываем поиск
       WikipediaSearchScreen searchScreen = mainScreen.clickSearchField();
       waitFor(1);
       
       // Ищем конкретную статью
       String searchQuery = "Android";
       searchScreen.enterSearchQuery(searchQuery);
       
       // Ожидаем результатов
       Assert.assertTrue(searchScreen.hasSearchResults(), 
           "Should have search results for 'Android'");
       
       // Открываем первую статью
       WikipediaArticleScreen articleScreen = searchScreen.clickFirstResult();
       waitFor(2);

       // Проверяем, что статья открылась
       Assert.assertTrue(articleScreen.isArticleDisplayed(), 
           "Article should be displayed");

       
       // Получаем заголовок статьи
       String articleTitle = articleScreen.getArticleTitle();
       
       // Проверяем, что заголовок не пустой и содержит искомое слово
       Assert.assertFalse(articleTitle.isEmpty(), 
           "Article title should not be empty");
       
       Assert.assertTrue(
           articleTitle.toLowerCase().contains(searchQuery.toLowerCase()) ||
           articleTitle.toLowerCase().contains("operating"),
           "Article title should be related to search query"
       );
       
       System.out.println("Article title verified: " + articleTitle);
   }
   
   /**
    * Тест 4: Прокрутка статьи и проверка элементов
    */
   @Test(priority = 4, description = "Scroll article and verify elements")
   public void testArticleScrolling() {
       // Открываем поиск
       WikipediaSearchScreen searchScreen = mainScreen.clickSearchField();
       waitFor(1);
       
       // Ищем статью с достаточным содержимым
       searchScreen.enterSearchQuery("Python");
       
       Assert.assertTrue(searchScreen.hasSearchResults(), 
           "Should have search results");
       
       // Открываем статью
       WikipediaArticleScreen articleScreen = searchScreen.clickFirstResult();
       waitFor(2);
       
       // Проверяем, что статья отображается
       Assert.assertTrue(articleScreen.isArticleDisplayed(), 
           "Article should be displayed");
       
       // Получаем заголовок
       String title = articleScreen.getArticleTitle();
       Assert.assertFalse(title.isEmpty(), 
           "Article should have a title");
       
       // Прокручиваем страницу вниз несколько раз
       articleScreen.scrollDown();
       waitFor(1);
       
       articleScreen.scrollDown();
       waitFor(1);
       
       articleScreen.scrollDown();
       waitFor(1);
       
       // Прокручиваем обратно вверх
       articleScreen.scrollUp();
       waitFor(1);
       
       // Проверяем, что статья все еще отображается после прокрутки
       Assert.assertTrue(articleScreen.isArticleDisplayed(), 
           "Article should still be displayed after scrolling");
       
       System.out.println("Successfully scrolled through article: " + title);
   }
   

}
