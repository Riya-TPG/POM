
package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.Delete_modal;

public class Delete_test {
    public static void main(String[] args) throws InterruptedException {
        System.setProperty("webdriver.chrome.driver", "C:\\Browser\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://java-test-haven.lovable.app/alerts");
        Delete_modal modal = new Delete_modal(driver);
        modal.confirmDelete();
        driver.quit();
    }
}

