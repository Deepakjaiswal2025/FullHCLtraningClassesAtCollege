package testScreenshotsCaptureDynamically;


import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;

import org.testng.annotations.Listeners;
import listeners.TestListener;

@Listeners(TestListener.class)
public class LoginTest extends BaseTest {

    @Test
    public void verifyTitle() {

        String actualTitle = driver.getTitle();
        Assert.assertEquals(actualTitle, "Wrong Title"); // Force fail
    }
}
