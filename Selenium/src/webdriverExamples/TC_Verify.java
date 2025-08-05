//script to verify title of the page and mouseover
package webdriverExamples;
//To access object identification methods
import org.openqa.selenium.By;
//To access webdriver classes & methods
import org.openqa.selenium.WebDriver;
//To access chrome browser
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class TC_Verify{
	static String url="http://183.82.103.245/nareshit/login.php";
	static String un="nareshit";
	static String pw="nareshit";
	static  String title1="OrangeHRM - New Level of HR Management";
	static String title2 = "OrangeHRM";
public static void main(String[] args) throws Exception
{
	//test steps i.e to automate step 1 launch browser 
	System.setProperty("webdriver.chrome.driver","C:\\Drivers\\chromedriver.exe");
	//create object 
	//WebDriver driver=new FirefoxDriver();
	WebDriver driver=new ChromeDriver();
	//navigate to the respective url i.e manual test case step 2 
	driver.navigate().to(url);
	//verify title
	if(driver.getTitle().equals(title1)) {
		System.out.println("Title matched");
	}
	else
	{
		System.out.println("Title not matched");
		System.out.println(driver.getTitle());
	}
	driver.findElement(By.name("txtUserName")).sendKeys(un);
	driver.findElement(By.name("txtPassword")).sendKeys(pw);
	Thread.sleep(4000);
	driver.findElement(By.name("Submit")).click();
	System.out.println("Login Completed");
	Thread.sleep(3000);//wait stmt
	//verify next page
	if(driver.getTitle().equals(title2)) {
		System.out.println("Title matched");
	}
	else
	{
		System.out.println("Title not matched");
		System.out.println(driver.getTitle());
	}
	//mouseover
	//test steps
	Actions ac=new Actions(driver);//Action class
	ac.moveToElement(driver.findElement(By.linkText("PIM"))).perform();
	System.out.println("mouseover completed");
	Thread.sleep(3000);
	driver.findElement(By.linkText("Add Employee")).click();
	System.out.println("submenu clicked");
	Thread.sleep(3000);
	driver.findElement(By.linkText("Logout")).click();
	System.out.println("Logout successful");
	Thread.sleep(3000);
	driver.close();//closes the browser
	
	
	
}
}
