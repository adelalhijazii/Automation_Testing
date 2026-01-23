package Brave;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TaskOne {
	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.setBinary(
        	"C:\\Program Files\\BraveSoftware\\Brave-Browser\\Application\\brave.exe"
        );

        WebDriver driver = new ChromeDriver(options);
        
        driver.get("https://katalon-demo-cura.herokuapp.com/");
        //driver.navigate().to("https://katalon-demo-cura.herokuapp.com/");
        
        //driver.navigate().back();
        //driver.navigate().forward();
        
        driver.manage().window().maximize();
        //driver.manage().window().minimize();
        
        //driver.findElement(By.id("btn-make-appointment")).click();
        WebElement MakeAppointment = driver.findElement(By.id("btn-make-appointment"));
        MakeAppointment.click();

        List<WebElement> inputs = driver.findElements(By.className("form-control"));
        String UserName = inputs.get(0).getAttribute("value");
        String Password = inputs.get(1).getAttribute("value");
        
        driver.findElement(By.name("username")).sendKeys(UserName);
        driver.findElement(By.name("password")).sendKeys(Password);
        driver.findElement(By.id("btn-login")).click();        
        
        WebElement ddl = driver.findElement(By.id("combo_facility"));
        Select Facility = new Select(ddl);
        Facility.selectByIndex(1);
        driver.findElement(By.id("chk_hospotal_readmission")).click();
        driver.findElement(By.id("radio_program_none")).click();
        driver.findElement(By.id("txt_visit_date")).sendKeys("30/01/2025");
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
