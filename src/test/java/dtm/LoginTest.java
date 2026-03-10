package dtm;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class LoginTest {

    WebDriver driver;

    @BeforeMethod
    public void setUp() {

        DriverFactory.initDriver("chrome");
        driver = DriverFactory.getDriver();

        driver.get("https://www.saucedemo.com");
    }

    @Test
    public void loginPageTitle() {

        String title = driver.getTitle();

        Assert.assertEquals(title, "Swag Labs",
                "Tieu de trang login khong dung");
    }

    @Test
    public void loginButtonDisplayed() {

        boolean displayed =
                driver.findElement(By.id("login-button")).isDisplayed();

        Assert.assertTrue(displayed,
                "Nut login khong hien thi");
    }

    @AfterMethod
    public void tearDown() {

        DriverFactory.quitDriver();
    }
}