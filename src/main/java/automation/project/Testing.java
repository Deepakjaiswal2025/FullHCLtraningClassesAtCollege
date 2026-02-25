package automation.project;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class Testing{

    // ================= ALERT / POPUP =================
    public static void AlertandPopup(WebDriver driver) {
        try {
            Alert alert = driver.switchTo().alert();
            System.out.println("Alert Text: " + alert.getText());
            alert.accept();
        } catch (Exception e) {
            System.out.println("No alert present");
        }
    }

    // ================= LOGIN =================
    public static void Login(WebDriver driver) {
        driver.findElement(By.linkText("Login")).click();
        driver.findElement(By.name("UserName")).sendKeys("admin");
        driver.findElement(By.name("Password")).sendKeys("password");
        driver.findElement(By.cssSelector(".btn")).click();
    }

    // ================= CREATE USER =================
    public static void CreateUser(WebDriver driver) {

        driver.findElement(By.linkText("Employee List")).click();
        driver.findElement(By.linkText("Create New")).click();

        driver.findElement(By.name("Name")).sendKeys("AutoUser1");
        driver.findElement(By.name("Salary")).sendKeys("100000");
        driver.findElement(By.name("DurationWorked")).sendKeys("40");

        Select selectGrade = new Select(driver.findElement(By.id("Grade")));
        selectGrade.selectByVisibleText("Middle");

        driver.findElement(By.name("Email")).sendKeys("AutoUser11@i.com");
        driver.findElement(By.cssSelector(".btn")).click();
    }

    // ================= LOG OFF =================
    public static void Logoff(WebDriver driver) {
        driver.findElement(By.linkText("Log off")).click();
    }

    // ================= FRAME HANDLING =================
    public static void HandleFrame(WebDriver driver) {
        driver.get("https://demoqa.com/frames");

        driver.switchTo().frame("frame1");
        System.out.println(
                driver.findElement(By.id("sampleHeading")).getText()
        );

        driver.switchTo().defaultContent();
    }

    // ================== WINDOW HANDLING =================
    public static void HandleMultipleWindows(WebDriver driver) {
        driver.get("https://demoqa.com/browser-windows");

        String parentWindow = driver.getWindowHandle();
        driver.findElement(By.id("windowButton")).click();

        Set<String> windows = driver.getWindowHandles();

        for (String win : windows) {
            if (!win.equals(parentWindow)) {
                driver.switchTo().window(win);
                System.out.println("Child Window Title: " + driver.getTitle());
                driver.close();
            }
        }
        driver.switchTo().window(parentWindow);
    }

    // ================= MOUSE ACTIONS =================
    public static void MouseActions(WebDriver driver) {
        driver.get("https://demoqa.com/buttons");

        Actions actions = new Actions(driver);

        WebElement singleClick =
                driver.findElement(By.xpath("//button[text()='Click Me']"));
        WebElement rightClick =
                driver.findElement(By.id("rightClickBtn"));
        WebElement doubleClick =
                driver.findElement(By.id("doubleClickBtn"));

        // Single Click
        actions.click(singleClick).perform();

        // Right Click
        actions.contextClick(rightClick).perform();

        // Double Click
        actions.doubleClick(doubleClick).perform();
    }

    // ================= MAIN METHOD =================
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // YOUR APPLICATION
        driver.get("http://eaapp.somee.com");
        Login(driver);
        CreateUser(driver);
        Logoff(driver);
        AlertandPopup(driver);

        // ADDITIONAL OPERATIONS
        HandleFrame(driver);
        HandleMultipleWindows(driver);
        MouseActions(driver);

        driver.quit();
    }
}
