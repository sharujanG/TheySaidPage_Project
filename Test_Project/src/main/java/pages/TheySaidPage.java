package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;
import pages.TheySaidPage;
import java.time.Duration;

public class TheySaidTest {
    private WebDriver driver;
    private TheySaidPage theySaidPage;

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://app.dev.theysaid.io/");
        theySaidPage = new TheySaidPage(driver);
    }

    @Test
    public void executeEndToEndFlow() {
        theySaidPage.login("testuser@example.com", "SecurePassword123");
        theySaidPage.createProject("Selenium QA Project");
        theySaidPage.uploadDocument("src/test/resources/sample_context.pdf");
        theySaidPage.publishAndSurvey();
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}