package webdriverExamples;
//To access webdriver classes & methods
import org.openqa.selenium.WebDriver;
//To access firefox browser
//import org.openqa.selenium.firefox.FirefoxDriver;
//To access chrome browser
import org.openqa.selenium.chrome.ChromeDriver;
//To access object identification methods
import org.openqa.selenium.By;

public class TC002 {
public static void main(String[] args) throws Exception
{
	//test steps i.e to automate step 1 launch browser 
	System.setProperty("webdriver.chrome.driver","C:\\Drivers\\chromedriver.exe");
	//create object 
	//WebDriver driver=new FirefoxDriver();
	WebDriver driver=new ChromeDriver();
	//navigate to the respective url i.e manual test case step 2 
	driver.navigate().to("http://183.82.103.245/nareshit/login.php");
	
	driver.findElement(By.name("txtUserName")).sendKeys("nareshit");
	driver.findElement(By.name("txtPassword")).sendKeys("nareshit");
	Thread.sleep(4000);
	driver.findElement(By.name("Submit")).click();
	Thread.sleep(3000);//wait stmt
	driver.findElement(By.linkText("Logout")).click();
	Thread.sleep(3000);
	driver.close();//closes the browser
	
	
	
}
}
