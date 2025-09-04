import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.Zip;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

class HomePageTest extends BaseTest {

    String productName = "Sauce Labs Fleece Jacket";


//1
    @Test
    public void CheckLogOutBtn() throws InterruptedException {
//        signIn();


        WebElement menu = new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.presenceOfElementLocated(By.className("bm-burger-button")));
        menu.click();

        WebElement logoutbtn = new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.presenceOfElementLocated(By.id("logout_sidebar_link")));
        logoutbtn.click();

        driver.quit();

    }

//    2
    @Test
    public void AboutBtnTest() throws InterruptedException {
//        signIn();

        WebElement menu = new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.presenceOfElementLocated(By.className("bm-burger-button")));
        menu.click();

        WebElement logoutbtn = new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.presenceOfElementLocated(By.id("about_sidebar_link")));
        logoutbtn.click();

        driver.quit();
    }



// 3
    @Test
    public void CheckProductOnCard() throws InterruptedException {
        CheckProductOnCard(productName);
    }
    public void CheckProductOnCard(String productName) throws InterruptedException {
//        signIn();
        addProductToCard(productName);


        WebElement cardIcon = driver.findElement(By.cssSelector("#shopping_cart_container > a > svg > path"));
        cardIcon.click();

        WebElement productOnCard = driver.findElement(By.xpath("//div[text()='"+productName+"']"));

        Assertions.assertEquals(productName, productOnCard.getText());




    }

    public void addProductToCard(String productName) throws InterruptedException {
        WebElement product = driver.findElement(By.xpath("//div[text()='"+productName+"']"));
        product.click();

        WebElement addToCartButton = driver.findElement(By.cssSelector(".btn_primary.btn_inventory"));
        addToCartButton.click();

        WebElement backBtn = driver.findElement(By.className("inventory_details_back_button"));
        backBtn.click();


    }
// 4
    @Test
    public void checkOutInformationTest() throws InterruptedException {
//        signIn();
        WebElement cardIcon = driver.findElement(By.cssSelector("#shopping_cart_container > a > svg > path"));
        cardIcon.click();

        WebElement checkoutBtn =driver.findElement(By.cssSelector("#cart_contents_container > div > div.cart_footer > a.btn_action.checkout_button"));
        checkoutBtn.click();

        WebElement name = driver.findElement(By.cssSelector("#first-name"));
        name.sendKeys("Diego");

        WebElement lastName =  driver.findElement(By.cssSelector("#last-name"));
        lastName.sendKeys("Solano");

        WebElement Zipcode = driver.findElement(By.cssSelector("#postal-code"));
        Zipcode.sendKeys("00000");

        WebElement btnContinue = driver.findElement(By.cssSelector("#checkout_info_container > div > form > div.checkout_buttons > input"));
        btnContinue.click();
//        driver.quit();

    }
//5
    @Test
    public void productsOnCheckOutOverview() throws InterruptedException {
//        signIn();
        CheckProductOnCard();

        WebElement checkoutBtn =driver.findElement(By.cssSelector("#cart_contents_container > div > div.cart_footer > a.btn_action.checkout_button"));
        checkoutBtn.click();
        WebElement name = driver.findElement(By.cssSelector("#first-name"));
        name.sendKeys("Diego");

        WebElement lastName =  driver.findElement(By.cssSelector("#last-name"));
        lastName.sendKeys("Solano");

        WebElement Zipcode = driver.findElement(By.cssSelector("#postal-code"));
        Zipcode.sendKeys("00000");

        WebElement btnContinue = driver.findElement(By.cssSelector("#checkout_info_container > div > form > div.checkout_buttons > input"));
        btnContinue.click();

//        checkOutInformationTest();

        WebElement productOnCheckOut = driver.findElement(By.xpath("//div[text()='"+productName+"']"));
        Assertions.assertEquals(productName, productOnCheckOut.getText());



    }
}
