package FireFox;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TaskOne {
	public static void main(String[] args) {
		
		WebDriverManager.firefoxdriver().setup();
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.get("https://katalon-demo-cura.herokuapp.com/");
		//driver.navigate().to("https://katalon-demo-cura.herokuapp.com/");
		
		//driver.navigate().back();
		//driver.navigate().forward();
		
		driver.manage().window().maximize();
		//driver.manage().window().minimize();
		
		//driver.findElement(By.id("btn-make-appointment")).click();
		WebElement MakeAppointment = driver.findElement(By.id("btn-make-appointment"));
		MakeAppointment.click();
		
		driver.findElement(By.id("txt-username")).sendKeys("John Doe");
		driver.findElement(By.id("txt-password")).sendKeys("ThisIsNotAPassword");
		driver.findElement(By.id("btn-login")).click();
		
		WebElement ddl = driver.findElement(By.id("combo_facility"));
		Select Facility = new Select(ddl);
		Facility.selectByValue("Hongkong CURA Healthcare Center");
		driver.findElement(By.id("chk_hospotal_readmission")).click();
		driver.findElement(By.id("radio_program_none")).click();
		//driver.findElement(By.id("txt_visit_date")).sendKeys("03/03/2026");
		
		WebElement dateInput = driver.findElement(By.id("txt_visit_date"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		//String dateValue = "30/01/2025";
		//js.executeScript("arguments[0].setAttribute('value', '" + dateValue + "');", dateInput);
		js.executeScript("arguments[0].setAttribute('value', '30/01/2025');", dateInput);
		
		driver.findElement(By.id("txt_comment")).sendKeys("Comment Comment Comment");
		driver.findElement(By.id("btn-book-appointment")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement confirmation = wait.until(
			ExpectedConditions.visibilityOfElementLocated(By.tagName("h2"))
		);
		String appointment = confirmation.getText();
		System.out.println(appointment);
		
		//driver.close();
		//driver.quit();
	}
}
