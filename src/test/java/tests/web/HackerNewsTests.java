package tests.web;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.web.MainPage;
import pages.web.NewestPage;

/**
 * Тестовые сценарии для сайта Hacker News
 */
public class HackerNewsTests extends BaseWebTest {
    
    private MainPage mainPage;
    
    @BeforeMethod
    public void setUpTest() {
        openMainPage();
        mainPage = new MainPage(driver);
    }
    
    /**
     * Тест 1: Проверка загрузки главной страницы и отображения основных элементов
     */
    @Test(priority = 1, description = "Verify main page loads correctly with all elements")
    public void testMainPageLoadsSuccessfully() {
        // Проверяем заголовок страницы
        String title = mainPage.getPageTitle();
        Assert.assertTrue(title.contains("Hacker News"), 
            "Page title should contain 'Hacker News'");
        
        // Проверяем отображение логотипа
        Assert.assertTrue(mainPage.isLogoDisplayed(), 
            "Hacker News logo should be displayed");
        
        // Проверяем наличие новостей
        int newsCount = mainPage.getNewsCount();
        Assert.assertTrue(newsCount > 0, 
            "Main page should display news items");
        Assert.assertTrue(newsCount >= 30, 
            "Main page should display at least 30 news items");
        
        // Проверяем наличие навигационных ссылок
        Assert.assertTrue(mainPage.getNavigationLinks().size() > 0, 
            "Navigation links should be present");
    }
    
    /**
     * Тест 2: Проверка навигации в раздел "new"
     */
    @Test(priority = 2, description = "Verify navigation to 'new' section")
    public void testNavigationToNewSection() {
        // Переходим в раздел "new"
        NewestPage newestPage = mainPage.goToNew();
        
        // Ожидаем загрузки страницы
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Проверяем, что URL изменился
        Assert.assertTrue(newestPage.isOnNewestPage(), 
            "Should navigate to newest page");
        
        // Проверяем наличие новостей на новой странице
        int newsCount = newestPage.getNewsCount();
        Assert.assertTrue(newsCount > 0, 
            "Newest page should display news items");
    }
    
    /**
     * Тест 3: Проверка навигации через разделы меню
     */
    @Test(priority = 3, description = "Verify navigation through different menu sections")
    public void testMenuNavigation() {
        // Проверяем начальный URL
        String initialUrl = mainPage.getCurrentUrl();
        Assert.assertTrue(initialUrl.contains("news.ycombinator.com"), 
            "Should be on Hacker News domain");
        
        // Переходим в раздел Ask
        mainPage.goToAsk();
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        String askUrl = mainPage.getCurrentUrl();
        Assert.assertTrue(askUrl.contains("/ask"), 
            "Should navigate to Ask section");
        
        // Возвращаемся на главную
        openMainPage();
        
        // Переходим в раздел Show
        mainPage.goToShow();
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        String showUrl = mainPage.getCurrentUrl();
        Assert.assertTrue(showUrl.contains("/show"), 
            "Should navigate to Show section");
        
        // Возвращаемся на главную
        openMainPage();
        
        // Переходим в раздел Jobs
        mainPage.goToJobs();
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        String jobsUrl = mainPage.getCurrentUrl();
        Assert.assertTrue(jobsUrl.contains("/jobs"), 
            "Should navigate to Jobs section");
    }
    
    /**
     * Тест 4: Проверка отображения новостей и кнопки "More"
     */
    @Test(priority = 4, description = "Verify news display and 'More' button functionality")
    public void testNewsDisplayAndMoreButton() {
        // Получаем количество новостей
        int initialNewsCount = mainPage.getNewsCount();
        Assert.assertTrue(initialNewsCount > 0, 
            "Should display news on main page");
        
        // Проверяем текст первой новости
        String firstNewsTitle = mainPage.getFirstNewsTitle();
        Assert.assertFalse(firstNewsTitle.isEmpty(), 
            "First news item should have a title");
        
        // Проверяем наличие кнопки More
        Assert.assertTrue(mainPage.isMoreLinkPresent(), 
            "More link should be present at the bottom");
    }
    
    /**
     * Тест 5: Проверка структуры страницы и количества элементов
     */
    @Test(priority = 5, description = "Verify page structure and element count")
    public void testPageStructure() {
        // Проверяем количество новостей (обычно 30 на странице)
        int newsCount = mainPage.getNewsCount();
        Assert.assertEquals(newsCount, 30, 
            "Main page should display exactly 30 news items");
        
        // Проверяем что каждая новость имеет заголовок
        Assert.assertTrue(mainPage.getNewsItems().size() == newsCount, 
            "All news items should have titles");
        
        // Проверяем что есть навигационные элементы
        Assert.assertTrue(mainPage.getNavigationLinks().size() >= 6, 
            "Should have at least 6 navigation links (new, past, comments, ask, show, jobs)");
    }
    
    /**
     * Тест 6: Проверка перехода на следующую страницу через More
     */
    @Test(priority = 6, description = "Verify pagination with More button")
    public void testPaginationWithMoreButton() {
        // Сохраняем текст первой новости
        String firstNewsBeforeClick = mainPage.getFirstNewsTitle();
        
        // Кликаем на кнопку More
        mainPage.clickMoreLink();
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Проверяем, что URL изменился и содержит параметр страницы
        String currentUrl = mainPage.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("?p="), 
            "URL should contain page parameter after clicking More");
        
        // Проверяем, что новости на второй странице отличаются
        String firstNewsAfterClick = mainPage.getFirstNewsTitle();
        Assert.assertNotEquals(firstNewsBeforeClick, firstNewsAfterClick, 
            "News on second page should be different from first page");
    }
}