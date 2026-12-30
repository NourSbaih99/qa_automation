package day_03;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class learn_drop_downlist {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeDriver driver = new ChromeDriver();
		
		
		//Open browser
		driver.get("https://www.hyrtutorials.com/p/html-dropdown-elements-practice.html");
		driver.manage().window().maximize();
		
		
		//Multiaction
		//Drop down list - single value  -- crtl 2 l 
		WebElement course = driver.findElement(By.id("course"));
		Select dropdown_1 = new Select(course);
		
		//dropdown_1.selectByIndex(1);
		//dropdown_1.selectByVisibleText("Java");
		dropdown_1.selectByValue("java");
		
		//hw > katalon - drop down list
		
		
		
		// Drop down list - multivalue selections
		WebElement ide = driver.findElement(By.id("ide"));
		Select dropdown_2 = new Select(ide);
		dropdown_2.selectByIndex(1);
		dropdown_2.selectByIndex(2);
		dropdown_2.selectByIndex(3);
		
		dropdown_2.deselectByIndex(1);
		
		
		
		
		
		
		
		
		
		
		
		
		
	
		
		
		
		
		
		
		
		

	}

}
