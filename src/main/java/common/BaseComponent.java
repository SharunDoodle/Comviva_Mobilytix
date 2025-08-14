package common;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;


public class BaseComponent {
    public static WebDriverWait wait;

    public static void highlightElement(WebDriver driver, WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.visibilityOf(element));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].style.border='1px solid purple'", element);
    }

    public static void unhighlightElement(WebDriver driver, WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].style.border=''", element);
    }




    public static String randomNumberGenerator(int length){
        String randomStr = RandomStringUtils.randomNumeric(length);
        System.out.println("Random string: " + randomStr);
        return randomStr;
    }

    public static boolean isDisplayed(WebElement wb) {
        boolean actual = false;
        try {
            if (wb.isDisplayed()) {
                actual = true;
            }
        } catch (Exception e) {
            System.out.println(e);
        }
        return actual;
    }

    public static boolean isSelected(WebElement element) {
        boolean blnValue = false;
        if (isDisplayed(element)) {
            blnValue = element.isSelected();
        }
        return blnValue;
    }

    public static boolean click(WebElement element) {
        boolean blnValue = false;
        if (isDisplayed(element)) {
            try {
                element.click();
                blnValue = true;
            } catch (Exception e) {
            }
        }
        return blnValue;
    }

    public static void sendKeys(WebElement element, String strValue) {
        if (isDisplayed(element)) {
            try {
                element.click();
                element.clear();
                element.sendKeys(strValue);
            } catch (Exception e) {
                System.out.println(e);
            }
        } else {
            Assert.assertTrue(false);
            System.out.println("Element not displayed");
        }
    }

    public static void clear(WebElement element) {
        if (isDisplayed(element)) {
            try {
                element.clear();
            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }

    public static List<String> getAllText(List<WebElement> element) {
        List<String> strList = new ArrayList<String>();
        for (int i = 0; i < element.size(); i++) {
            strList.add(element.get(i).getText());
        }
        return strList;
    }

    public static String getText(WebElement element) {
        String str = "";
        if (isDisplayed(element)) {
            try {
                str = element.getText();
            } catch (Exception e) {
                System.out.println(e);
            }
        }
        return str;
    }


}
