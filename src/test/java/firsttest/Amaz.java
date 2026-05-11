package firsttest;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Amaz {

	public static void main(String[] args) {
		//WebDriverManager.chromedriver().setup();
		 WebDriverManager.firefoxdriver().setup();
		 WebDriver driver = new FirefoxDriver();
		//WebDriver driver =new ChromeDriver();
	
		driver.get("https://www.amazon.in/");
		String s =driver.getTitle();
		
		System.out.println(s);
		driver.manage().window().maximize();
		
	driver.findElement(By.xpath("//input[@id='twotabsearchtextbox' and @class='nav-input nav-progressive-attribute']")).sendKeys("macbook pro m4 max");
		driver.findElement(By.xpath("//input[@id='nav-search-submit-button']")).click();
		System.out.println(driver.getTitle());
		List<WebElement> ll=driver.findElements(By.xpath("//div[@role='listitem']"));
		System.out.println(ll.size());
		
		
		//List<WebElement> ll=driver.findElements(By.x);
		//driver.findElement(By.xpath("(//div[@role='listitem']/child::div[1]/child::div[1]/child::div[1]/child::div[1]/child::span[1]/child::div[1]/child::div[1]/child::div[1]/child::div[2]/child::div[1]/child::div[1]/child::div[1]/child::a[1]/child::h2[@class='a-size-medium a-spacing-none a-color-base a-text-normal'])[1]");)
//		
		for(WebElement ele:ll)
		{
			System.out.println(ele.getText());
		}
		
		String exp="Apple 2024 MacBook Pro Laptop with M4 Max chip with 14‑core CPU and 32‑core GPU: Built for Apple Intelligence, (14.2″) Liquid Retina XDR Display, 36GB Unified Memory, 1TB SSD Storage; Space Black";
		WebElement ele =driver.findElement(By.xpath("(//div[@role='listitem']/child::div[1]/child::div[1]/child::div[1]/child::div[1]/child::span[1]/child::div[1]/child::div[1]/child::div[1]/child::div[2]/child::div[1]/child::div[1]/child::div[1]/child::a[1]/child::h2[@class='a-size-medium a-spacing-none a-color-base a-text-normal'])[1]"));
		String act=ele.getText();
		Assert.assertEquals(exp,act);
		{
			System.out.println(act);
		}
		//WebElement ele=driver.findElement(By.xpath());
//		Actions act=new Actions(driver);
//		act.moveToElement(null)
		
		driver.close();

	}

}
