package dtm;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class TitleTest {

    WebDriver driver;

    @BeforeMethod
    public void setUp() {

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com");
    }

    @Test(description = "Kiem thu tieu de trang chu")
    public void testTitle() {

        String expectedTitle = "Swag Labs";
        String actualTitle = driver.getTitle();

        Assert.assertEquals(actualTitle, expectedTitle,
                "Tieu de trang khong dung!");
    }

    @Test(description = "Kiem thu URL trang chu")
    public void testURL() {

        String actualUrl = driver.getCurrentUrl();

        Assert.assertTrue(actualUrl.contains("saucedemo"),
                "URL khong hop le!");
    }

    // Test thêm 1: kiểm thử Page Source
    @Test(description = "Kiem thu noi dung page source")
    public void testPageSource() {

        String source = driver.getPageSource();

        Assert.assertTrue(source.contains("Swag Labs"),
                "Page source khong chua noi dung mong doi!");
    }

    // Test thêm 2: kiểm tra form login hiển thị
    @Test(description = "Kiem tra form dang nhap co hien thi")
    public void testLoginFormDisplayed() {

        boolean usernameDisplayed =
                driver.findElement(By.id("user-name")).isDisplayed();

        boolean passwordDisplayed =
                driver.findElement(By.id("password")).isDisplayed();

        boolean loginButtonDisplayed =
                driver.findElement(By.id("login-button")).isDisplayed();

        Assert.assertTrue(usernameDisplayed);
        Assert.assertTrue(passwordDisplayed);
        Assert.assertTrue(loginButtonDisplayed);
    }

    @AfterMethod
    public void tearDown() {

        driver.quit();
    }
}