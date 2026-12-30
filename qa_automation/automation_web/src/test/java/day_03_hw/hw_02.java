package day_03_hw;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class hw_02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		ChromeDriver driver = new ChromeDriver();

		//Open browser
		driver.get("https://katalon-demo-cura.herokuapp.com/");
		driver.manage().window().maximize();

		//Login
		driver.findElement(By.xpath("//a[@id='btn-make-appointment']")).click();
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("John Doe");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("ThisIsNotAPassword");
		driver.findElement(By.xpath("//button[@id='btn-login']")).click();

		//Select facility - third option
		Select facility = new Select(driver.findElement(By.xpath("//select[@id='combo_facility']")));
		facility.selectByIndex(2);

		//Check the checkbox "Apply for hospital readmission"
		driver.findElement(By.xpath("//input[@id='chk_hospotal_readmission']")).click();

		//Radio button
		driver.findElement(By.xpath("//input[@id='radio_program_medicare']")).click();

		//Select a date
		WebElement visitDate = driver.findElement(By.xpath("//input[@id='txt_visit_date']"));
		visitDate.sendKeys("09/09/2026");
		visitDate.sendKeys(Keys.ESCAPE);

		//Add comment
		driver.findElement(By.xpath("//textarea[@id='txt_comment']")).sendKeys("t");

		//Click "Book Appointment"
		driver.findElement(By.xpath("//button[@id='btn-book-appointment']")).click();

		String text = driver.findElement(By.xpath("//h2")).getText();
		System.out.print(text);

		//quit browser
		driver.quit();

	}

}
