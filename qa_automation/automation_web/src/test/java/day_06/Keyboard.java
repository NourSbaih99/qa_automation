package day_06;



import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class Keyboard {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeDriver driver = new ChromeDriver();

		//Open browser
		driver.get("https://jqueryui.com/selectable/");
		driver.manage().window().maximize();
		
		driver.switchTo().frame(0);
		
		
		
		WebElement item_1 = driver.findElement(By.xpath("//li[text()='Item 1']"));
		WebElement item_2 = driver.findElement(By.xpath("//li[text()='Item 2']"));
		WebElement item_3 = driver.findElement(By.xpath("//li[text()='Item 3']"));
	
		
		
		Actions builder = new Actions(driver);
		
		builder.keyDown(Keys.CONTROL).click(item_1).click(item_2).click(item_3).perform();
		
		

	}

}
