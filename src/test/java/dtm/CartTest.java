package dtm;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class CartTest {

    WebDriver driver;

    @BeforeMethod
    public void setUp() {

        DriverFactory.initDriver("chrome");
        driver = DriverFactory.getDriver();

        driver.get("https://www.saucedemo.com");
    }

    @Test
    public void cartIconDisplayed() {

        boolean cartDisplayed =
                driver.findElement(By.className("shopping_cart_link")).isDisplayed();

        Assert.assertTrue(cartDisplayed,
                "Icon gio hang khong hien thi");
    }

    @Test
    public void pageContainsCartText() {

        String source = driver.getPageSource();

        Assert.assertTrue(source.contains("Swag"),
                "Trang khong chua noi dung mong doi");
    }

    @AfterMethod
    public void tearDown() {

        DriverFactory.quitDriver();
    }
}