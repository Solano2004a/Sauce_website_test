import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BaseTest {
    WebDriver driver;

    @BeforeEach
    public  void Setup() throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        ChromeOptions chromeOptions = new ChromeOptions();

        Thread.sleep(1000);
        chromeOptions.addArguments("guest");

        driver = new ChromeDriver(chromeOptions);
        driver.get("https://www.saucedemo.com/v1/");
        driver.manage().window().maximize();

        WebElement userNameTextBox = new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.presenceOfElementLocated(By.id("user-name")));
        userNameTextBox.sendKeys("standard_user");

        WebElement pass = new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.presenceOfElementLocated(By.name("password")));
        pass.sendKeys("secret_sauce");

        WebElement btn = driver.findElement(By.id("login-button"));
        btn.click();
    }

    @AfterEach
    public void CleanUp(){
        driver.quit();
    }
}
