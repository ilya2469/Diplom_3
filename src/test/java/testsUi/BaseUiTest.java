package testsUi;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pageobject.ConstructorPage;
import pageobject.LoginPage;
import pageobject.MainPage;
import pageobject.RegisterPage;

import java.time.Duration;

public class BaseUiTest {

    protected WebDriver driver;
    protected MainPage mainPage;
    protected LoginPage loginPage;
    protected RegisterPage registerPage;
    protected ConstructorPage constructorPage;

    @Before
    public void setUp() {
        String browser = System.getProperty("browser", "chrome");

        if ("yandex".equalsIgnoreCase(browser)) {
            // запуск через YandexDriver
            System.setProperty("webdriver.chrome.driver",
                    "/Users/ilyaaleksandrovic/Downloads/yandexdriver");
            driver = new ChromeDriver();
        } else {
            // по умолчанию Chrome
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));

        mainPage = new MainPage(driver);
        loginPage = new LoginPage(driver);
        registerPage = new RegisterPage(driver);
        constructorPage = new ConstructorPage(driver);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

