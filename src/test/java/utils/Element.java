package utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class Element extends DriverManager
{
    public static void scrollIntoView(WebElement webElement)
    {
        new Actions(webDriver).scrollToElement(webElement).perform();
    }
}
