package testNG;

import org.testng.annotations.Test;

/*
 * 1)open application 
 * 2) Login
 * 3) Logout
 * 
 */

public class MyFirstTestCase {
	@Test(priority= 9)
    void oppenapp() {
    	System.out.println("opening application....");
    }
	@Test(priority= 9)
    void login() {
    	System.out.println("Login in application");
    	
    }
	@Test(priority= 9)
    void logout() {
    	System.out.println("Log out from application...");
    }

}
