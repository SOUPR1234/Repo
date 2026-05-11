package firsttest;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class test1 {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\soumi\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
	
		driver.manage().window().maximize();
		
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		//enter user name 
		driver.findElement(By.xpath("//input[@id='user-name']")).sendKeys("standard_user");
		//enter password
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("secret_sauce");
		//enter the login button
		driver.findElement(By.xpath("//input[@id='login-button']")).click();
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		//enter logout button
		//driver.findElement(By.xpath("//button[@id='react-burger-menu-btn']")).click();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		//WebDriverWait w=new WebDriverWait(driver, Duration.ofSeconds(10));
		
	//WebElement ele= w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[contains(text(),'Logout')]")));
//		Actions actions = new Actions(driver);
//		actions.moveToElement(ele).perform();
//		driver.findElement(By.xpath("//a[contains(text(),'Logout')]")).click();
		//click add to cart option for "Sauce Lab backpack"
		List<WebElement> lst =driver.findElements(By.xpath("//div[@class='inventory_item_name ']"));
		System.out.println(lst.size());
		for(WebElement el:lst)
		{
			System.out.println(el.getText());
		}
		WebElement ele1=driver.findElement(By.xpath("//div[contains(text(),'Swag Labs')]"));
		if(ele1.isDisplayed())
		{
			System.out.println("Swaglab");
		}
		else
		{
			
		}
		WebElement ll=driver.findElement(By.xpath("//span[contains(text(),'Products')]"));
		if(ll.isDisplayed())
		{
			System.out.println("products");
		}
		else
		{}
		
		driver.findElement(By.xpath("//button[@name='add-to-cart-sauce-labs-backpack']")).click();
		driver .findElement(By.xpath("//div[contains(text(),'Sauce Labs Bike Light')]")).click();
		driver.findElement(By.xpath("//button[@id='add-to-cart']")).click();
		driver.findElement(By.xpath("//button[@id='back-to-products']")).click();
		//count the remove option
		List<WebElement> ls= driver.findElements(By.xpath("//button[contains(text(),'Remove')]"));
		int ls1=ls.size();
		//System.out.println(ls.size());
		WebElement wl =driver.findElement(By.xpath("//div[@id='shopping_cart_container']"));
		String s =wl.getText();
		int n=Integer.parseInt(s);
		if(ls1==n)
		{
			System.out.println("passed");
		}
		else
		{
			System.out.println("not ");
		}
		//System.out.println(wl.getText());
//		
//		
		//filter the itemfrom dropdown
//		WebElement elem=driver.findElement(By.xpath("//select[@class='product_sort_container']"));
//		Select sel=new Select(elem);
//		sel.selectByVisibleText("Price (low to high)");
//		driver.findElement(By.xpath("//button[@name='add-to-cart-sauce-labs-backpack']")).click();
//		driver .findElement(By.xpath("//div[contains(text(),'Sauce Labs Bike Light')]")).click();
//		driver.findElement(By.xpath("//button[contains(text(),'Add to cart')]")).click();
//		driver.findElement(By.xpath("//button[@id='back-to-products']")).click();
		//click cart button
		//driver.findElement(By.xpath("//div[@id='shopping_cart_container']")).click();
		//click checkout option
		//driver.findElement(By.xpath("//button[@id='checkout']")).click();
		//fill the checkout information
//		driver.findElement(By.xpath("//input[@id='first-name']")).sendKeys("soumitra");
//		driver.findElement(By.xpath("//input[@id='last-name']")).sendKeys("Pradhan");
//		driver.findElement(By.xpath("//input[@id='postal-code']")).sendKeys("721659");
//		driver.findElement(By.xpath("//input[@id='continue']")).click();
		//click finish option on overview page
		//driver.findElement(By.xpath("//button[@id='finish']")).click();
		//ChromeDriver driver=new ChromeDriver();
		// TODO Auto-generated method stub

	}

}
