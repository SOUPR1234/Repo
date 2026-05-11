package Selenium;

//import io.cucumber.messages.types.Duration;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
public class Swag {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.gov.uk/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
driver.manage().window().maximize();
		//home page
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		WebElement ele=driver.findElement(By.xpath("//a[@id='logo']"));
		System.out.println(ele.getText());
		WebElement ele12=driver.findElement(By.xpath("//h2[contains(text(),' Services and information')]"));
		//h2[contains(text(),' Services and information')]
		System.out.println(ele12.getText());
		WebElement ele13=driver.findElement(By.xpath("//h2[contains(text(),'    Government activity')]"));
		System.out.println(ele13.getText());
		//department page
	driver.findElement(By.xpath("//a[@class='govuk-link gem-c-cards__link gem-print-force-link-styles'][contains(text(),'Departments')]")).click();
//		System.out.println(driver.getTitle());
//		System.out.println(driver.getCurrentUrl());	
		
		//search field
		driver.findElement(By.xpath("//input[@id='filter-organisations-list']")).sendKeys("Department for Environment, Food & Rural Affairs");
		//click search item
		driver.findElement(By.xpath("//*[@id=\"department-for-environment-food-rural-affairs\"]/div[1]/h3/a")).click();
//		                             //*[@id=\"department-for-environment-food-rural-affairs\"]/div[1]/h3/a
		//open the new page
//		System.out.println(driver.getTitle());
//		System.out.println(driver.getCurrentUrl());
//		
//		//verify the logo of new page
//		WebElement ele2=driver.findElement(By.xpath("//div[@class='gem-c-organisation-logo brand--department-for-environment-food-rural-affairs']"));
//		System.out.println(ele2.getText());
//		
//		//find the minister section
//		WebElement ele3=driver.findElement(By.xpath("//h2[normalize-space()='Our ministers']"));
//		System.out.println(ele3.getText());
//		
//	//find all the minister
//		List<WebElement> ele4=driver.findElements(By.xpath("//div[@id='people']/section[1]/div[2]/div"));
//		System.out.println(ele4.size());
//		 for(WebElement minister: ele4)
//		    {
//			 System.out.println(minister.getText());
//		    }
//	//find the list of lfeature
//		 List<WebElement>ele5=driver.findElements(By.xpath("//section[@id='featured-documents']/div[contains(@class,'govuk-grid-row') and contains(@data-module,'ga4-link-tracker')]/div"));
//		 System.out.println(ele5.size());
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		//WebElement ele1=driver.findElement(By.xpath("//h1[@class='homepage-header__title']/span[contains(text(),'The best place to find government services and information')]"));
	//WebElement ele1=driver.findElement(By.xpath("//*[@id=\"content\"]/header/div/div[1]/h1/span"));
	//System.out.println(ele1.getText());
		
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//
//		WebElement text = wait.until(ExpectedConditions.visibilityOfElementLocated(
//		        By.xpath("//h1[@class='homepage-header__title']/span[contains(text(),'The best place to find government services and information')]")
//		));
//
//		System.out.println(text.getText());


		//System.out.println(ele1.getText());
		
		
//		
	
//		
		
		
		
		
		
		
		
		//driver.quit();
		
		//driver.findElement(By.xpath("//input[@id='search-main-fa4ea6b0']")).sendKeys("Department for Environment, Food & Rural Affairs");
		//enter user name 
		//driver.findElement(By.xpath("//input[@id='user-name']")).sendKeys("standard_user");
		//enter password
		//driver.findElement(By.xpath("//input[@id='password']")).sendKeys("secret_sauce");
		//enter the login button
//		driver.findElement(By.xpath("//input[@id='login-button']")).click();
//		System.out.println(driver.getTitle());
//		System.out.println(driver.getCurrentUrl());
//		
//		driver.findElement(By.xpath("//button[@name='add-to-cart-sauce-labs-backpack']")).click();
//		driver .findElement(By.xpath("//div[contains(text(),'Sauce Labs Bike Light')]")).click();
//		driver.findElement(By.xpath("//button[@id='add-to-cart']")).click();
//		driver.findElement(By.xpath("//a[@class='shopping_cart_link']")).click();
//		List<WebElement> ll=driver.findElements(By.xpath("//div[@class='inventory_item_name']"));
//		System.out.println(ll.size());
//		driver.findElement(By.xpath("//button[@id='checkout']")).click();
//		driver.findElement(By.xpath("//input[@id='first-name']")).sendKeys("soumitra");
//		driver.findElement(By.xpath("//input[@id='last-name']")).sendKeys("pradhan");
//		driver.findElement(By.xpath("//input[@id='postal-code']")).sendKeys("721659");
//		driver.findElement(By.xpath("//input[@id='continue']")).click();
//		
		
		
	}

}
