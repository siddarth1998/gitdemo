package POM;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;


public class testCases {


    static WebDriver driver;
    @Test
    public void setup(){

        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
            driver.get("https://www.google.com/");
            driver.manage().window().maximize();


    }

//    @Test
//    public void testlogin(){
//
//        loginPage lp = new loginPage(driver);
//        lp.setUser_name_loc("Admin");
//        lp.setUser_password_loc("admin123");
//        lp.clickLogin();
//        System.out.println("hi");
//
//    }
//
//    @AfterClass
//    public static void teardown(){
//        driver.quit();
//    }
//

}
