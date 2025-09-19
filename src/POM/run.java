package POM;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class run {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://vtnz-booking.appointy.com/locationl");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[type='email']")));
        emailField.sendKeys("appointy.test.customer+customer1@gmail.com");

        WebElement passwordField = driver.findElement(By.cssSelector("input[type='password']"));
        passwordField.sendKeys("Appointy@1234");

        WebElement loginBtn = driver.findElement(By.xpath("//div[@class='MuiBox-root jss34']"));
        loginBtn.click();

        WebElement inputField = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("input[placeholder='Enter alphanumeric vehicle plate number']")
        ));

        // Remove focus
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("if(document.activeElement) document.activeElement.blur();");

        WebElement myProfile = driver.findElement(By.xpath("//button[.//span[text()='Customer']]"));
        myProfile.click();

        WebElement myAppointment = driver.findElement(By.xpath("//li[normalize-space()='My Appointments']"));
        myAppointment.click();



        // Reload loop every 5 seconds
        int reloadCount = 100;
        for (int i = 1; i <= reloadCount; i++) {
            System.out.println("Reloading page " + i + " time(s)");

            Thread.sleep(10000); // ⏱ Wait for 5 seconds before each reload
            driver.navigate().refresh();


        }

        // Optional: close browser at the end
        driver.quit();
    }
}
