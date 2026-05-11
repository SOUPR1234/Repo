package Selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Webtable {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.tutorialspoint.com/selenium/practice/webtables.php");
		List<WebElement> row=driver.findElements(By.xpath("//table/tbody/tr"));
		System.err.println(row.size());
		List<WebElement> col=driver.findElements(By.xpath("//table/tbody/tr/td"));
	System.err.println(col.size());
//		for(int r=1;r<row.size();r++)
//		{
//			for(int c=0;c<col.size();c++)
//			{
//				String data=driver.findElement(By.xpath("//table[@class='table table-striped mt-3']/tbody/tr["+r+"]/td["+c+"]")).getText();
//				System.err.println(data);
//				
//			}
//		}
		driver.close();
		

	}

}
