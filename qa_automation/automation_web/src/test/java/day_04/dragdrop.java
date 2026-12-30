package day_04;

import java.awt.Desktop.Action;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class dragdrop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		
		
		ChromeDriver driver = new ChromeDriver();

		//Open browser
		driver.get("https://jqueryui.com/droppable/");
		driver.manage().window().maximize();
		
		// Switch to frame 
		driver.switchTo().frame(0);
		
		// draggable element 
		WebElement draggable = driver.findElement(By.id("draggable"));
		
		// droppable element 
		WebElement droppable = driver.findElement(By.id("droppable"));
		
		//Drag and drop action
		Actions add = new Actions(driver);
		//Should add perform to work for actions
		add.dragAndDrop(draggable, droppable).perform();
		
		driver.quit();
		


	}

}
