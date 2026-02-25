package page_Object_Model;


import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import page_Object_Model.RegistrationPage;

public class RegisterTest {

    WebDriver driver;

    @BeforeClass
    void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("http://127.0.0.1:5500/HTML%20Tutorial/Register_page/index.html");
    }

    @Test
    void testRegistration() {

        RegistrationPage rp = new RegistrationPage(driver);

        rp.setFirstName("Deepak");
        rp.setMiddleName("Kumar");
        rp.setLastName("Jaiswal");
        rp.setEmail("deepak@gmail.com");
        rp.setPassword("deepak@123");
        rp.setMobile("9876543210");
        rp.selectGender();
        rp.setCourse("Automation Testing");
        rp.setBranch("CSE");
        rp.setSemester("8");
        rp.setJob("Automation Engineer");
        rp.setTechnology("Selenium");
        rp.clickLogin();
    }

    @AfterClass
    void tearDown() {
        driver.quit();
    }
}
