package pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Delete_modal {
    WebDriver driver;
    WebDriverWait wait;

    public Delete_modal(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }


    public void confirmDelete() throws InterruptedException {
        WebElement delete = driver.findElement(By.xpath("//button[text()='Delete Item']"));
        delete.click();
            Thread.sleep(5000);
        WebElement confirm = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Delete']")));
        confirm.click();
            Thread.sleep(5000);
    }



}

