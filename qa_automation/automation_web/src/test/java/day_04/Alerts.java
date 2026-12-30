package day_04;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alerts {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeDriver driver = new ChromeDriver();

		//Open browser
		driver.get("https://www.selenium.dev/selenium/web/alerts.html#");
		driver.manage().window().maximize();
		
		
		//Alert type - Simple Alert
		//getText(), accept
		driver.findElement(By.id("alert")).click();
		String alert_text = driver.switchTo().alert().getText();
		System.out.println(alert_text);
		driver.switchTo().alert().accept();
		
	
		
		
		//Confirmation Alert
		//getText(),accept ,dismiss()
		driver.findElement(By.id("confirm")).click();
		String alert_text2 = driver.switchTo().alert().getText();
		System.out.println(alert_text2);
		driver.switchTo().alert().dismiss();
		
		
		
		//Promit Alert
		//getText(),accept ,dismiss(),sendKeys()
		
		driver.findElement(By.id("prompt")).click();
		String alert_text3 = driver.switchTo().alert().getText();
		System.out.println(alert_text3);
		driver.switchTo().alert().sendKeys("Test Text");
		driver.switchTo().alert().accept();
		
		
		
		
		
		driver.quit();
		
		

	}

}
