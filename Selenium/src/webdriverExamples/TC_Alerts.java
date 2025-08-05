package webdriverExamples;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
//To access webdriver classes & methods
import org.openqa.selenium.WebDriver;
//To access chrome browser
import org.openqa.selenium.chrome.ChromeDriver;

//automation script for retrieving text from alert box and how to click on ok/cancel button in alert
public class TC_Alerts {
	static String url="http://183.82.103.245/nareshit/login.php";
	static String un="nareshit";
	static String pw="nareshit";
	static  String title1="OrangeHRM - New Level of HR Management";
	static String title2 = "OrangeHRM";
public static void main(String[] args) throws Exception
{
	//test steps for alerts and pops 
	System.setProperty("webdriver.chrome.driver","C:\\Drivers\\chromedriver.exe");
	//create object 
	//WebDriver driver=new FirefoxDriver();
	WebDriver driver=new ChromeDriver();
	//navigate to the respective url i.e manual test case step 2 
	driver.navigate().to(url);
	driver.findElement(By.name("txtUserName")).sendKeys(un);
	driver.findElement(By.name("Submit")).click();
	Thread.sleep(3000);
Alert a=driver.switchTo().alert();//switch to execution of alert box from web page
	System.out.println(a.getText());//retrieves the text in alert box
	a.accept();
	driver.findElement(By.name("txtPassword")).sendKeys(pw);
	driver.findElement(By.name("Submit")).click();
	Thread.sleep(3000);
	System.out.println("login completed");
	driver.findElement(By.linkText("Logout")).click();
	driver.close();
	

}
}
