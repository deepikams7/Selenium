//window handlers -- script to automate how to navigate from one tab to another

package webdriverExamples;
import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_WindHand {
	public static void main(String[] args) throws Exception {
		//Test Steps
	System.setProperty("webdriver.chrome.driver","C:\\Drivers\\chromedriver.exe");
	//create object 
	WebDriver driver=new ChromeDriver();
	//get() is similar to navigate.to() method goes to specified url bt little more time to load the page
	//1st window-this is url is given by sir and its in drivers folder so that path is given
	driver.get("file:///C:/Drivers/multiplewindows.html");
	Thread.sleep(3000);
	//2nd window
	driver.findElement(By.id("btn2")).click();
	Thread.sleep(3000);
	//3rd window
	driver.findElement(By.id("btn3")).click();
	Thread.sleep(3000);
	//getwindowhandles() retrieves multiple window info.Assign to an arraylist of string type
	ArrayList<String> windowinfo =new ArrayList(driver.getWindowHandles());
	//get(0) here means 1st window. index starts from 0. Switch.to.window() used to navigate from tab to another
	driver.switchTo().window(windowinfo.get(0));
	Thread.sleep(3000);
	//driver.close();// close() to close the current window/browser
	
	driver.quit();//to close all the windows 
	

	}}