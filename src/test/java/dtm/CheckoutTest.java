package dtm;

import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutTest {

    @Test(groups = {"smoke", "regression"})
    public void checkoutSuccess() {

        String page = "checkout_complete";

        Assert.assertTrue(page.contains("complete"),
                "Thanh toan that bai");
    }

    @Test(groups = {"regression"})
    public void checkoutCancel() {

        boolean cancelled = true;

        Assert.assertTrue(cancelled,
                "Huy thanh toan that bai");
    }
}