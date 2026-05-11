package firsttest;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Locator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//System.setProperty("webdriver.chrome.driver","C:\\Users\\soumi\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		driver.get("http://www.deadlinkcity.com/");
		List<WebElement> list=driver.findElements(By.tagName("a"));
		System.out.println(list.size());
		int rescode;
		int brokenlink=0;
		for(WebElement ele:list)
		{
			String s=ele.getAttribute("href");
			//System.out.println(s);
			try {
				
				URL url=new URL(s);
				HttpURLConnection hc=(HttpURLConnection) url.openConnection();
				hc.setRequestMethod("HEAD");
				hc.connect();
				rescode=hc.getResponseCode();
				if(rescode>=400)
				{
					System.out.println(s);
					brokenlink++;
					
				}
			}
			catch(Exception e)
			{System.out.println(e);}
		}
		System.out.println("total deadlink"+brokenlink);
		driver.close();
	}
	

}
