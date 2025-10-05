package org.retributors.webtesting.seleium_testing_kaushik;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class App {
	
	
	/*	Test 1 Objective:  
	 	Entering Correct username and password and on submission 
	 	Verify new page URL contains practicetestautomation.com/logged-in-successfully/
	    Verify new page contains expected text ('Congratulations' or 'successfully logged in')
		Verify button Log out is displayed on the new page
		
		@comradekaushik
	*/
	public static void logintest1() {
		WebDriver driver = new ChromeDriver();
		System.out.println("--** TESTCASE 1 STARTS **--");
        
        try {
        	
        		
        		
            driver.get("https://practicetestautomation.com/practice-test-login/");
            
            WebElement usernameField = driver.findElement(By.id("username"));
            WebElement passwordField = driver.findElement(By.id("password"));
            WebElement submitbutton = driver.findElement(By.id("submit"));
            
            String username  = new String("student");
            String password  = new String("Password123");
            
            usernameField.sendKeys(username);
            Thread.sleep(2500);
            
            passwordField.sendKeys(password);
            Thread.sleep(2500);
             
            submitbutton.click();
            Thread.sleep(5000);
            
            //verify url 
            String expectedURL = new String("https://practicetestautomation.com/logged-in-successfully/");
            String currentURL = driver.getCurrentUrl();
            
            if(expectedURL.equals(currentURL)) {
            		System.out.println("Login Test 1 => URL matched");
            }
            
            else {
        			System.out.println("TESTCASE 1 Error encountered while verifying URL!");
        			System.out.println("Login Test 1 => URL mismatched");
        		
            }
            //verify text
            String expectedText = new String("Congratulations "+ username + ". You successfully logged in!");
            String pageBodyText = driver.findElement(By.tagName("strong")).getText();
            if(expectedText.equals(pageBodyText)) {
            		System.out.println("Login Test 1 =>  TEXT matched");
            }
            else {
            		System.out.println("TESTCASE 1 Error encountered while verifying text!");
            		
            }
            
            //verify logout button
            String expectedButtonText = new String("Log out");
            
            By logoutLocator = By.xpath("//a[text()='Log out']");
            WebElement logoutLink = driver.findElement(logoutLocator);
            String linkText = logoutLink.getText();
            if(expectedButtonText.equals(linkText)) {
        			System.out.println("Login Test 1 =>  Logout button displayed!");
            }
            else {
        			System.out.println("TESTCASE 1 Error encountered while verifying logout button!");
        		
            }
            
                       
            Thread.sleep(5000); 	
        }
        catch(Exception e) {
        		e.printStackTrace();
        }
        finally {
            
            driver.quit();
            System.out.println("---** TESTCASE 1 ENDS **---");
            System.out.println(" ");
        }
		
	}
	
	
	/*	Test 2 Objective: 
	 	Entering incorrectUser as username and correct password and on submission 
	 	Verify error message is displayed
	 	Verify error message text is Your username is invalid!
	 	
	 	@comradekaushik
	*/
	public static void logintest2() {
		WebDriver driver = new ChromeDriver();
		System.out.println(" ");
		System.out.println("--** TESTCASE 2 STARTS **--");
        
        try {
        		
            driver.get("https://practicetestautomation.com/practice-test-login/");
            
            WebElement usernameField = driver.findElement(By.id("username"));
            WebElement passwordField = driver.findElement(By.id("password"));
            WebElement submitbutton = driver.findElement(By.id("submit"));
            
            String username  = new String("incorrectUser");
            String password  = new String("Password123");
            
            usernameField.sendKeys(username);
            Thread.sleep(2500);
            
            passwordField.sendKeys(password);
            Thread.sleep(2500);
             
            submitbutton.click();
            Thread.sleep(5000);
            List<WebElement> errorelements = driver.findElements(By.id("error"));

            // If the list size is greater than 0, the element exists
            if (errorelements.size() > 0) {
            		System.out.println("Login Test 2 =>  error message displayed!");
            		WebElement errorField = driver.findElement(By.id("error"));
                String errortext = errorField.getText();
                if(errortext.equals("Your username is invalid!")) {
                		System.out.println("Login Test 2 =>  error text matched! => " + errortext);
                		
                }
            } else {
            		System.out.println("Login Test 2 =>  error message not displayed");
                return ;
            }
            
            
            
            
            	
        }
        catch(Exception e) {
        		e.printStackTrace();
        }
        finally {
            
            driver.quit();
            System.out.println("---** TESTCASE 2 ENDS **---");
            System.out.println(" ");
        }
		
	}
	
	
	/*	Test 3 Objective: 
	 	Entering Correct username and incorrect password and on submission 
	 	Verify error message is displayed
		Verify error message text is Your password is invalid!
		
		@comradekaushik
	*/
	
	
	
	
	public static void logintest3() {
		WebDriver driver = new ChromeDriver();
		System.out.println(" ");
		System.out.println("--** TESTCASE 3 STARTS **--");
        
        try {
        		
            driver.get("https://practicetestautomation.com/practice-test-login/");
            
            WebElement usernameField = driver.findElement(By.id("username"));
            WebElement passwordField = driver.findElement(By.id("password"));
            WebElement submitbutton = driver.findElement(By.id("submit"));
            
            String username  = new String("student");
            String password  = new String("incorrectPassword");
            
            usernameField.sendKeys(username);
            Thread.sleep(2500);
            
            passwordField.sendKeys(password);
            Thread.sleep(2500);
             
            submitbutton.click();
            Thread.sleep(5000);
            List<WebElement> errorelements = driver.findElements(By.id("error"));

            // list size > 0, the element exists also no exception thrown @comradekaushik
            if (errorelements.size() > 0) {
            	System.out.println("Login Test 3 =>  error message displayed!");
            	WebElement errorField = driver.findElement(By.id("error"));
                String errortext = errorField.getText();
                if(errortext.equals("Your password is invalid!")) {
                		System.out.println("Login Test 3 =>  error text matched! => " + errortext);
                		
                }
            } else {
            		System.out.println("Login Test 3 =>  error message not displayed");
                return ;
            }
            
            
            
            
            	
        }
        catch(Exception e) {
        		e.printStackTrace();
        }
        finally {
            
            driver.quit();
            System.out.println("---** TESTCASE 3 ENDS **---");
        }
		
	}
	
	
	
	
    public static void main( String[] args )
    {
    		
        // System.setProperty("webdriver.chrome.driver", "/path/to/your/chromedriver");

        
        logintest1();
        logintest2();
        logintest3();
    }
        

        
        
}




