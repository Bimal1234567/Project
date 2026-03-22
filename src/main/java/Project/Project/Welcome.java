package Project.Project;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import com.google.common.io.Files;

public class Welcome {
	@Test
	public void seleniumTest() throws IOException
	{
		WebDriver driver;
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://amazon.com");
		WebElement element=driver.findElement(By.id("nav-search-dropdown-card"));
		Select select=new Select(element);
		List<WebElement> element1=select.getOptions();
		System.out.println(element1);
//		((JavascriptExecutor)driver).executeScript("scroll(0,9000)");
//		Actions ac=new Actions(driver);
//		WebElement element=driver.findElement(By.xpath("//*[text()='Amazon Music']"));
//		ac.moveToElement(element).click().perform();
		driver.close();
		
//		driver.findElement(By.name("q")).sendKeys("Iphone X",Keys.ENTER);
//		driver.findElement(By.xpath("//*[text()='Apple iPhone X (Silver, 256 GB)']")).click();
//	    String x= driver.findElement(By.xpath("//div[@class='hl05eU']")).getText();
//	    System.out.println(x);
	    
		

	}
}
