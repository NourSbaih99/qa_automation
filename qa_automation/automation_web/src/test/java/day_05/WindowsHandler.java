package day_05;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowsHandler {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://www.w3schools.com/js/default.asp");
		driver.manage().window().maximize();
				
				
		driver.findElement(By.linkText("Try it Yourself »")).click();

		
		
		String title = driver.getTitle();
		System.out.println(title);
		
		String currentURL = driver.getCurrentUrl();
		System.out.println(currentURL);
		
		
		//Return ref number for the current opened window 
//		String windowHandle = driver.getWindowHandle();
//		System.out.println(windowHandle);
		
		Set<String> windowHandles = driver.getWindowHandles();
		System.out.println(windowHandles);
		
		// create list for switching 
		List <String> ls = new ArrayList(windowHandles);
		
//		for (String num: ls) {
//			System.out.println(num);
//		}
		
		
		driver.switchTo().window(ls.get(1));
		
		String title2 = driver.getTitle();
		System.out.println(title);
		
		String currentURL2 = driver.getCurrentUrl();
		System.out.println(currentURL);
		
		
		//driver.quit();
		

	}

}
