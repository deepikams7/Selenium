//to automate selection of dropdown box and checkbox
package webdriverExamples;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
public class TC_Dropdown {
public static void main(String args[]) throws Exception{
    //Test Steps
System.setProperty("webdriver.chrome.driver","C:\\Drivers\\chromedriver.exe");
WebDriver driver = new ChromeDriver();
driver.navigate().to("http://183.82.103.245/nareshit/login.php");
System.out.println(driver.getTitle());
driver.findElement(By.name("txtUserName")).sendKeys("nareshit");
driver.findElement(By.name("txtPassword")).sendKeys("nareshit");
driver.findElement(By.name("Submit")).click();
Thread.sleep(3000);
System.out.println("Login completed");
//Enter into frame
driver.switchTo().frame("rightMenu");//rightmenu is frame id
Select st = new Select(driver.findElement(By.name("loc_code")));
//st.selectByVisibleText("Emp. ID");
//st.selectByIndex(1);
st.selectByValue("0");//since value attribute is not given
Thread.sleep(3000);
driver.findElement(By.name("loc_name")).sendKeys("5676");
Thread.sleep(3000);
driver.findElement(By.xpath("//input[@value='Search']")).click();//to click on search button
Thread.sleep(3000);
driver.findElement(By.name("chkLocID[]")).click();//to click on checkbox
Thread.sleep(3000);
driver.findElement(By.xpath("//input[@value='Delete']")).click();//to click on delete button
Thread.sleep(3000);
//Exit from frame
driver.switchTo().defaultContent();//exit from switch
driver.findElement(By.linkText("Logout")).click();//since logout is present outside the frame
driver.close();

}
}