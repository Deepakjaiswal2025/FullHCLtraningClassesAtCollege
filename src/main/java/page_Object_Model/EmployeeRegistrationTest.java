package page_Object_Model;


import java.time.Duration;
import java.util.Scanner;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import page_Object_Model.EmployeeRegistrationForm;

public class EmployeeRegistrationTest {

    WebDriver driver;
    EmployeeRegistrationForm register;
//    Scanner sc = new Scanner(System.in);
// 
//    String fn;
//
//    String ln;
//    
//    String email;
// 
//    String pwd ;
//    
//    String cpwd;
//  
//    String mb ;
//    String dob;
//    
//    String gender;
//  
//    String add;
//
//    String state ;
//   
//    String city;
//  
//    String pincode;
//    
//    String dprt;
//    
//    String qlf;
    

    @BeforeClass
    void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("http://127.0.0.1:5500/HTML%20Tutorial/College/Registraion_Page/index.html");
//        System.out.println("Enter first name");
//        fn = sc.next();
//        System.out.println("Enter last name");
//        ln = sc.next();
//        System.out.println("Enter email");
//        email = sc.next();
//        System.out.println("Enter password");
//        pwd = sc.next();
//        System.out.println("Enter confirmpassword");
//        cpwd = sc.next();
//        System.out.println("Enter mobile number");
//         mb = sc.next();
//        System.out.println("Enter DOB ");
//        dob = sc.next();
//        System.out.println("Enter gender name");
//        gender = sc.next();
//        System.out.println("Enter address");
//        add = sc.next();
//        System.out.println("Enter state name");
//        state = sc.next();
//        System.out.println("Enter city name");
//         city = sc.next();
//        System.out.println("Enter pincode");
//        pincode = sc.next();
//        System.out.println("Enter departmen name");
//        dprt = sc.next();
//        System.out.println("Enter your Qulification");
//        qlf = sc.next();
//        
        
        register = new EmployeeRegistrationForm(driver);
    }

    @Test
    void testEmployeeRegistration() throws InterruptedException {

        register.setFirstName("Deepak");
        register.setLastName("Jaiswal");
        register.setEmail("deepak@gmail.com");
        register.setPassword("Deepak@123");
        register.setConfirmPassword("Deepak@123");
        register.setMobile("9876543210");
        register.setDOB("1999-08-15");
        register.selectGender("Male");
        register.setAddress("Delhi");
        register.setCity("New Delhi");
        register.setState("Delhi");
        register.setPincode("110001");
        register.selectDepartment("Testing");
        register.setQualification("B.Tech");
    	
//    	register.setFirstName(fn);
//    	register.setLastName(ln);
//    	register.setEmail(email);
//    	register.setPassword(pwd);
//    	register.setConfirmPassword(cpwd);
//    	register.setMobile(mb);
//    	register.setDOB(dob);
//    	register.selectGender(gender);
//    	register.setAddress(add);
//    	register.setCity(city);
//    	register.setState(state);
//    	register.setPincode(pincode);
//    	register.selectDepartment(dprt);
//    	register.setQualification(qlf);
        
        Thread.sleep(3000);

        register.clickRegister();
    }
    
    

    @AfterClass
    void tearDown() {
        driver.quit();
    }
}

