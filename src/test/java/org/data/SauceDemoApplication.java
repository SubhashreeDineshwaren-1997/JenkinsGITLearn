package org.data;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class SauceDemoApplication {
	@Test
	public void tc01() {
		WebDriver driver=new ChromeDriver();
		driver.get("https://sauce-demo.myshopify.com/");
		driver.manage().window().maximize();
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
	    driver.findElement(By.xpath("//a[text()='Home']")).click();
	    driver.findElement(By.xpath("//div[@class='seven columns offset-by-one desktop']/descendant::a[text()='Search']")).click();
	    System.out.println("Execution Completed");
		System.out.println("Pipeline Changed");
		System.out.println("Changed Code");
	}

}
