package TestNG;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class TestNG_Key {
	
	
ChromeDriver driver;
	
	@BeforeMethod
	public void setup() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://jqueryui.com/selectable/");
	}
	
	
	@Test
	public void selectMultipleElements() {
		
		//Switch to iframe
		driver.switchTo().frame(0);
		
		//Locate items
		WebElement item_1 = driver.findElement(By.xpath("//li[text()='Item 1']"));
		WebElement item_2 = driver.findElement(By.xpath("//li[text()='Item 2']"));
		WebElement item_3 = driver.findElement(By.xpath("//li[text()='Item 3']"));
		
		// Ctrl + click to select multiple items
		Actions builder = new Actions(driver);
		builder.keyDown(Keys.CONTROL).click(item_1).click(item_2).click(item_3).perform();
	}
	
	
	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

}
