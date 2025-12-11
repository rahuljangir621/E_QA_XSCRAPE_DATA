package demo.wrappers;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */
    WebDriver driver;
    WebDriverWait wait;

    public Wrappers(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // public Wrappers(ChromeDriver driver) {
    //     throw new UnsupportedOperationException("Not supported yet.");
    // }

    public void navigate_to_url(String url) {
        try {
            if (!(driver.getCurrentUrl().equals(url))) {
                driver.get(url);
            }
        } catch (Exception e) {
            System.out.println("Error occurred during navigation to URL: " + e);
        }
    }

    public void click(By locator) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            WebElement element = driver.findElement(locator);

            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView(true); arguments[0].click();", element);

        } catch (Exception e) {
            System.out.println("error occers during click on element " + e);

        }
    }

    public String getText(By locator) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            WebElement element = driver.findElement(locator);
            return element.getText();

        } catch (Exception e) {
            System.out.println("error occers during geting text of element " + e);

        }
        return null;
    }

    public void type(By locator, String value) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            element.clear();
            element.sendKeys(value);
            element.submit();

        } catch (Exception e) {
            System.out.println("error occers during type on element " + e);

        }

    }

    public List<WebElement> get_list_of_items(By locator) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            List<WebElement> get_search_items_list = driver.findElements(locator);
            return get_search_items_list;
        } catch (Exception e) {
            System.out.println("error occers during search list on element " + e);

        }
        return null;
    }

    public String getTitleofResult(WebElement element, By locator) {
        try {
            String titleOfSearchResult = "";
            WebElement gettext = element.findElement(locator);
            titleOfSearchResult = gettext.getText();

            return titleOfSearchResult;

        } catch (Exception e) {
            System.out.println("error occers during get TEXT on element ");
        }
        return null;
    }

    public String get_attirbute(String attrbute_value, By locator) {
        try {

            String attirbute_value = "";
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            WebElement gettext = driver.findElement(locator);
            attirbute_value = gettext.getAttribute(attrbute_value);

            return attirbute_value;

        } catch (Exception e) {
            System.out.println("error occers during get TEXT on element ");
        }
        return null;
    }


    public void waitfor(ExpectedCondition<?> conditions) {
        try {
            wait.until(conditions);

        } catch (Exception e) {
            System.out.println("error occers during wait on element " + e);

        }
    }

public void keep_scholling(WebElement element) {
    try {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", element);

    } catch (Exception e) {
        System.out.println("Error occurred during scrolling to element " + e);

    }

}
 public boolean get_win_status(WebElement element,By locator) {
        try {

            wait.until(ExpectedConditions.visibilityOf(element));
            WebElement elem = element.findElement(locator);
            return  elem.isDisplayed();


        } catch (Exception e) {
            return false;
        }
    }
    public long get_epoch_time() {
        try {
            long epochTime = System.currentTimeMillis();
            return epochTime;

        } catch (Exception e) {
            System.out.println("Error occurred while getting epoch time: " + e);
            return 0;
        }
    }   
}
