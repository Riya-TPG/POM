package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.Mouse_action;

public class Mouse_test {
    public static void main(String[] args) throws InterruptedException {

        System.setProperty("webdriver.chrome.driver", "C:\\Browser\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://java-test-haven.lovable.app/mouse-actions");
        Mouse_action mouseAction = new Mouse_action(driver);
        mouseAction.hoverAndClickOption();
        driver.quit();
    }
}
