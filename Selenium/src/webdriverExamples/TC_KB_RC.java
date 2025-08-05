
// script to automate keyboard actions using ROBOT(JAVA CLASS)
package webdriverExamples;
//import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;



public class TC_KB_RC {

	public static void main(String[] args) throws Exception {
		//Test Steps
	System.setProperty("webdriver.chrome.driver","C:\\Drivers\\chromedriver.exe");
	WebDriver driver=new ChromeDriver();
	driver.navigate().to("http://183.82.103.245/nareshit/login.php");
	driver.findElement(By.name("txtUserName")).sendKeys("nareshit");
	driver.findElement(By.name("txtPassword")).sendKeys("nareshit");
	//to press tab from keyboard
	//create Robot class and import its package
	Robot r=new Robot();
	r.keyPress(KeyEvent.VK_TAB);
	r.keyRelease(KeyEvent.VK_TAB);
	System.out.println("Tab pressed and released");
	Thread.sleep(3000);
	r.keyPress(KeyEvent.VK_ENTER);
	r.keyRelease(KeyEvent.VK_ENTER);
	System.out.println("ENTER pressed and released");
	Thread.sleep(3000);
	System.out.println("Login completed");
	Thread.sleep(3000);
	
	driver.findElement(By.linkText("Logout")).click();
	driver.close();
	

	}

}
