package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;

public class loginPage {

    WebDriver driver;

     //constructor
    loginPage(WebDriver driver){
        this.driver = driver;
    }

    //locator

   By user_name_loc = By.xpath("//input[@placeholder='Username']");
   By password_loc = By.xpath("//input[@placeholder='Password']");
   By submit_loc = By.xpath("//button[normalize-space()='Login']");

   //action methods


    public void setUser_name_loc(String user){
        driver.findElement(user_name_loc).sendKeys(user);


    }
    public void setUser_password_loc(String pwd){
        driver.findElement(password_loc).sendKeys(pwd);


    }
    public void clickLogin(){
        driver.findElement(submit_loc).click();


    }




}
