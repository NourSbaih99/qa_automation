package day_03_hw;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class hw_01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
ChromeDriver driver = new ChromeDriver();
		
		
		//Open browser
		driver.get("https://katalon-demo-cura.herokuapp.com/");
		driver.manage().window().maximize();
		
		//Login
		driver.findElement(By.id("btn-make-appointment")).click();
		driver.findElement(By.name("username")).sendKeys("John Doe");
		driver.findElement(By.name("password")).sendKeys("ThisIsNotAPassword");
		driver.findElement(By.id("btn-login")).click();
		
		
		//Select facility - third option
		Select facility = new Select(driver.findElement(By.id("combo_facility")));
		facility.selectByIndex(2);  
		
		//Check the checkbox " Apply for hospital readmission"
		driver.findElement(By.id("chk_hospotal_readmission")).click();
		
		
		//Radio button 
		driver.findElement(By.id("radio_program_medicare")).click();
		
		//Select a date
		//driver.findElement(By.name("visit_date")).sendKeys("09/09/2026");
		WebElement visitDate = driver.findElement(By.id("txt_visit_date"));
		visitDate.sendKeys("09/09/2026");
		visitDate.sendKeys(Keys.ESCAPE);
		
		//Add comment
		//driver.findElement(By.id("txt_comment")).click();
		driver.findElement(By.id("txt_comment")).sendKeys("t");
		
		
		//Click "Book Appointment" 
		driver.findElement(By.id("btn-book-appointment")).click();
		
		
		String text = driver.findElement(By.tagName("h2")).getText();
		System.out.print(text);
		
		//quit browser
		driver.quit();

	}

}
