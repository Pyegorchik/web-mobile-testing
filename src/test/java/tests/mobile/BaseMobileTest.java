package tests.mobile;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.SkipException;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class BaseMobileTest {
    
    protected AndroidDriver driver;
    private static final String APPIUM_SERVER_URL = "http://127.0.0.1:4723";
    
    @BeforeClass
    public void setUp() throws MalformedURLException {
        // 1. Удаляем старые версии приложения (чистый запуск)
        // cleanupOldAppVersions();
        
        // 2. Получаем путь к APK
        File appFile = getAppFileFromResources();
        System.out.println("Используем APK: " + appFile.getAbsolutePath());
        
        // 3. Настраиваем Appium с КОНКРЕТНОЙ активностью
        UiAutomator2Options options = new UiAutomator2Options();
        
        // Базовые настройки
        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setDeviceName("emulator-5554");
        options.setPlatformVersion("13.0");
        
        // КРИТИЧЕСКИ ВАЖНО: Указываем конкретную активность
        // Выберите ОДНУ из этих двух:
        options.setAppPackage("org.wikipedia.alpha");
        // options.setAppActivity("org.wikipedia.YIR25Icon"); // Первая иконка
        
        // ИЛИ попробуйте вторую, если первая не работает:
        options.setAppActivity("org.wikipedia.main.MainActivity");
        
        // ЕЩЕ ВАЖНЕЕ: Указываем путь к APK
        options.setApp(appFile.getAbsolutePath());
        
        // Дополнительные параметры для устранения конфликтов
        // options.setCapability("appWaitActivity", "org.wikipedia.*");
        // options.setCapability("appWaitPackage", "org.wikipedia.alpha");
        
        // Параметры для стабильности
        // options.setCapability("noReset", true);        // Не сбрасывать данные приложения
        // options.setCapability("autoGrantPermissions", true);
        // options.setCapability("disableWindowAnimation", true);
        // options.setCapability("ignoreHiddenApiPolicyError", true);
        // options.setCapability("uiautomator2ServerLaunchTimeout", 60000);
        // options.setCapability("uiautomator2ServerInstallTimeout", 60000);
        
        // Ключевой параметр: указываем конкретную активность для запуска
        // options.setCapability("appWaitForLaunch", true);
        
        // Запускаем драйвер
        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }
    
    private File getAppFileFromResources() {
        try {
                // Попробуем альтернативный путь (для Maven стандарт)
                File appFile = new File("src/test/resources/apps/app-alpha-universal-release.apk");
            
            if (!appFile.exists()) {
                throw new RuntimeException(
                    "APK файл не найден! Искали в:\n" +
                    "1. src/test/java/tests/resources/apps/\n" +
                    "2. src/test/resources/apps/\n" +
                    "Положите APK в одну из этих папок."
                );
            }
            
            return appFile;
        } catch (Exception e) {
            throw new RuntimeException("Ошибка загрузки APK: " + e.getMessage(), e);
        }
    }



    /**
     * Очищает старые версии приложения
     */
    private void cleanupOldAppVersions() {
        try {
            String[] packages = {
                "org.wikipedia",
                "org.wikipedia.alpha", 
                "org.wikipedia.beta"
            };
            
            for (String pkg : packages) {
                Process process = Runtime.getRuntime().exec("adb shell pm uninstall " + pkg);
                process.waitFor();
                System.out.println("Попытка удаления пакета: " + pkg);
            }
        } catch (Exception e) {
            System.out.println("Ошибка при очистке: " + e.getMessage());
        }
    }
}
