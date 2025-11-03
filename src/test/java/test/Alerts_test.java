package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.Alerts;

public class Alerts_test {
    public static void main(String[] args) throws InterruptedException {
        System.setProperty("webdriver.chrome.driver", "C:\\Browser\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();


        driver.get("https://java-test-haven.lovable.app/alerts");


        Alerts alertsPage = new Alerts(driver);


        alertsPage.handleAlert();
        Thread.sleep(2000);
        alertsPage.handleConfirm();
        Thread.sleep(2000);
        alertsPage.handlePrompt("Riya");
        Thread.sleep(2000);


        driver.quit();
    }
}
