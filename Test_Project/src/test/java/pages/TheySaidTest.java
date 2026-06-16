package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import java.io.File;

public class TheySaidPage {
    private final WebDriver driver;

    private final By loginBtn = By.xpath("//*[text()='Log In']");
    private final By emailInput = By.cssSelector("input[type='email']");
    private final By passwordInput = By.cssSelector("input[type='password']");
    private final By submitBtn = By.cssSelector("button[type='submit']");
    private final By createProjectBtn = By.xpath("//*[text()='Create Project']");
    private final By projectNameInput = By.cssSelector("input[placeholder='Project Name']");
    private final By saveProjectBtn = By.xpath("//*[text()='Save']");
    private final By teachAiTab = By.xpath("//*[text()='Teach AI']");
    private final By fileUploadInput = By.cssSelector("input[type='file']");
    private final By publishBtn = By.xpath("//*[text()='Publish']");
    private final By takeSurveyBtn = By.xpath("//*[text()='Take Survey']");

    public TheySaidPage(WebDriver driver) {
        this.driver = driver;
    }

    public void login(String email, String password) {
        driver.findElement(loginBtn).click();
        driver.findElement(emailInput).sendKeys(email);
        driver.findElement(passwordInput).sendKeys(password);
        driver.findElement(submitBtn).click();
    }

    public void createProject(String name) {
        driver.findElement(createProjectBtn).click();
        driver.findElement(projectNameInput).sendKeys(name);
        driver.findElement(saveProjectBtn).click();
    }

    public void uploadDocument(String filePath) {
        driver.findElement(teachAiTab).click();
        File file = new File(filePath);
        driver.findElement(fileUploadInput).sendKeys(file.getAbsolutePath());
    }

    public void publishAndSurvey() {
        driver.findElement(publishBtn).click();
        driver.findElement(takeSurveyBtn).click();
    }
}