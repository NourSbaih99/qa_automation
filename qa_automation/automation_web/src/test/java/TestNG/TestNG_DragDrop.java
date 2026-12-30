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

public class TestNG_DragDrop {
	
	
ChromeDriver driver;
WebElement draggable, droppable;
	
	@BeforeMethod
	public void setup() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://jqueryui.com/droppable/");
	}
	
	@Test
	public void selectMultipleElements() {
		
		//Switch to iframe
		driver.switchTo().frame(0);
		
		// draggable element 
		draggable = driver.findElement(By.id("draggable"));
				
		// droppable element 
		droppable = driver.findElement(By.id("droppable"));
				
		//Drag and drop action
		Actions add = new Actions(driver);
		add.dragAndDrop(draggable, droppable).perform();
	}
	
	
	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

}
