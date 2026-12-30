package day_01;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class learn_basic {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		
		
		//driver.navigate().to("https://katalon-demo-cura.herokuapp.com/");
		//driver.navigate().back();
		driver.get("https://katalon-demo-cura.herokuapp.com/");
		driver.manage().window().maximize();
		//driver.findElement(By.partialLinkText("info@")).click();
		
		driver.findElement(By.id("btn-make-appointment")).click();
		driver.findElement(By.name("username")).sendKeys("John Doe");
		driver.findElement(By.name("password")).sendKeys("ThisIsNotAPassword");
		driver.findElement(By.id("btn-login")).click();
		
		//String text = driver.findElement(By.tagName("h2")).getText();
		//System.out.print(text);
		
		//driver.quit();
		
		//driver.findElement(By.linkText("info@katalon.com")).click();
		
		
		
		
		
		

	}

}
