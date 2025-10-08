package valid;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GenralTest {
	
	
	
	public static void main(String[] args) throws InterruptedException {
		
		
		WebDriver l = new ChromeDriver();
		l.get("https://www.facebook.com/");
		

		l.get(" https://www.facebook.com/");
		Thread.sleep(3000);
		WebElement email = l.findElement(By.id("email"));
		email.sendKeys("9789268944");



		String attribute = email.getAttribute("value");
		System.out.println(attribute);

		WebElement pass = l.findElement(By.id("pass"));
		pass.sendKeys("Bhar@thi234");

		String attribute2 = pass.getAttribute("value");
		System.out.println(attribute2);
	}
	
	
	
	

}
