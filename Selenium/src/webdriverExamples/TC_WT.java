

package webdriverExamples;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_WT {

	public static void main(String[] args) throws Exception {
		System.setProperty("webdriver.chrome.driver","C:\\Drivers\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("file:///C:/Drivers/WebTable.html");
		//findelements() identifies multiple elements of same group.you must give the xpath here
		//to get the no of rows and cols and rowcol count (i.e row*col)
		//size() is predefined method present in findelements
		int row=driver.findElements(By.xpath("//*[@id=\"idCourse\"]/tbody/tr")).size();
		int col=driver.findElements(By.xpath("//*[@id=\"idCourse\"]/tbody/tr[1]/td")).size();
		int row_col=driver.findElements(By.xpath("//*[@id=\"idCourse\"]/tbody/tr/td")).size();
	
	System.out.println(row);
	System.out.println(col);
	System.out.println(row_col);
	
	//Datacell - xpath must be used
	//the below stmt is used to used to data for a particular cell ie 2nd row 2nd column
	//tr->table row and td->table column data
	String celldata=driver.findElement(By.xpath("//*[@id='idCourse']/tbody/tr[2]/td[2]")).getText();
	System.out.println(celldata);
	//Data-table-> to get the whole table data and display it
	for(int i=1;i<=row;i++) {
	// row ( we found out earlier) or 7(row count of that specific web table) can be used
	String data=driver.findElement(By.xpath("//*[@id='idCourse\']/tbody/tr["+i+"]")).getText();
	//getText() is used to retrieve data from table
	//note in xpath [+i+] is used
	System.out.println(data);
	Thread.sleep(3000);
	
	}
	
driver.close();	
	
}}
