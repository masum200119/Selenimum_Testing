package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class StaticDropdown {
    public static void main(String[] args) throws InterruptedException {
        // Set the ChromeDriver path
        System.setProperty("webdriver.chrome.driver", 
                "C:\\Users\\masum\\eclipse-workspace\\Testing\\Drivers\\chromedriver.exe");

        // Launch Chrome
        WebDriver driver = new ChromeDriver();

        driver.get("https://www.tutorialspoint.com/tutor_connect/index.php");

        // Locate dropdown and create Select object
        Select s = new Select(driver.findElement(By.xpath("//select[@name='selType']")));

        // Select by value
        s.selectByValue("name");
        Thread.sleep(1000);

        // Select by index
        s.selectByIndex(0);
        Thread.sleep(1000);

        // Select by visible text
        s.selectByVisibleText("By Subject");
        Thread.sleep(1000);

        // Quit browser
        driver.quit();
    }
}
