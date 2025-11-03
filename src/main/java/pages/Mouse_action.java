package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class Mouse_action {
    WebDriver driver;
    Actions actions;


    public Mouse_action(WebDriver driver) {
        this.driver = driver;
        this.actions = new Actions(driver);
    }


    public void hoverAndClickOption() throws InterruptedException {

        WebElement menu = driver.findElement(By.xpath("//button[text()='Hover Me']"));
        actions.moveToElement(menu).perform();
        Thread.sleep(1000);

        WebElement option = driver.findElement(By.xpath("//div[contains(text(),'Menu Item 3')]"));
        actions.moveToElement(option).click().perform();
        Thread.sleep(2000);
    }
}
