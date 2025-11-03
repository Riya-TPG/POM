package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Alerts {
    WebDriver driver;


    public Alerts(WebDriver driver) {
        this.driver = driver;
    }


    By alertButton = By.id("alert-btn");
    By confirmButton = By.id("confirm-btn");
    By promptButton = By.id("prompt-btn");


    public void handleAlert() throws InterruptedException {
        driver.findElement(alertButton).click();
        Thread.sleep(1000);
        Alert alert = driver.switchTo().alert();
        System.out.println("Alert text: " + alert.getText());
        alert.accept();
        System.out.println("✅ Alert handled successfully!");
    }


    public void handleConfirm() throws InterruptedException {
        driver.findElement(confirmButton).click();
        Thread.sleep(1000);
        Alert confirm = driver.switchTo().alert();
        System.out.println("Confirm text: " + confirm.getText());
        confirm.accept();
        System.out.println("✅ Confirm handled successfully!");
    }


    public void handlePrompt(String inputText) throws InterruptedException {
        driver.findElement(promptButton).click();
        Thread.sleep(1000);
        Alert prompt = driver.switchTo().alert();
        System.out.println("Prompt text: " + prompt.getText());
        prompt.sendKeys(inputText);
        prompt.accept();
        System.out.println("✅ Prompt handled successfully with input: " + inputText);
    }
}
