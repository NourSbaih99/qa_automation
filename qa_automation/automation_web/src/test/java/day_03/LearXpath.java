package day_03;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearXpath {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeDriver driver = new ChromeDriver();
		
		
		//Open browser
		driver.get("https://katalon-demo-cura.herokuapp.com/");
		driver.manage().window().maximize();
		
		//XPath > when no locastor work
		// xpath as a perfirnance - skower than the other selectors
		// Absolute xpath 
		// Relative xpath > attribute xpath TeBase Xpathxt
		// attribute xpath
		// rule >> //tagname[@attribute="value"]
		
		
		//driver.findElement(By.xpath("//a[@id=\"btn-make-appointment\"]")).click();
		
		
		//text based xpath
		// rule > //tagname[text()="value"] 
		//driver.findElement(By.xpath("//a[text()=\"Make Appointment\"]")).click();
		
		// xpath and contains for attribute based 
		// rule >> //tagname[contains(@attribute,"value")]
		//driver.findElement(By.xpath("//a[contains(@id,\"Appointment\")")).click();
		
		
		
		// xpath and contains for text based 
		// rule //tagname >> //a[contains(text(),"Make")
		//driver.findElement(By.xpath("//a[contains(text(),\"Make\")")).click();
		//driver.findElement(By.xpath("//a[contains(text(),'Make')]")).click();
		driver.findElement(By.xpath("//a[starts-with(text(),'Make')]")).click();
		
		
		//driver.findElement(By.xpath("//a[ends-with(@id,'Appointment')")).click();
		
		
		

	}

}
