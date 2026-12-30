package day_04;

import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.latest.filesystem.model.File;

public class ScreenShots {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		
		ChromeDriver driver = new ChromeDriver();

		//Open browser
		driver.get("https://katalon-demo-cura.herokuapp.com/");
		driver.manage().window().maximize();
		driver.findElement(By.id("btn-make-appointment")).click();
		
		
		// Screenshot  command 2
		java.io.File src = driver.getScreenshotAs(OutputType.FILE);
		//To save inside the project  . replacing the path
		java.io.File des = new java.io.File("./images/1.png");
		FileUtils.copyFile(src, des);
		
		
		
		driver.quit();
		

	}

}
