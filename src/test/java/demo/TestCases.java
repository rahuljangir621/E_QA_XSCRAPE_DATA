package demo;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.io.File;
import java.io.FileWriter;
import java.util.HashMap;

import com.fasterxml.jackson.databind.ObjectMapper;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import org.testng.Assert;

import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;
    Wrappers action;
    SoftAssert soft = new SoftAssert();
    ObjectMapper objectMapper = new ObjectMapper();

    /*
     * TODO: Write your tests here with testng @Test annotation.
     * Follow `testCase01` `testCase02`... format or what is provided in
     * instructions
     */

    /*
     * Do not change the provided methods unless necessary, they will help in
     * automation and assessment
     */
    @BeforeTest
    public void startBrowser() {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

        driver = new ChromeDriver(options);
        action = new Wrappers(driver);

        driver.manage().window().maximize();
    }

    @Test
    public void testCase01() {
        boolean status = false;
        action.navigate_to_url("https://www.scrapethissite.com/pages/");
        Assert.assertTrue(driver.getCurrentUrl().contains("scrapethissite"), "URL Mismatch");
        action.click(By.xpath("//a[text()='Hockey Teams: Forms, Searching and Pagination']"));
        List<HashMap<String, Object>> teams = new ArrayList<HashMap<String, Object>>();
        action.click(By.xpath("//a[contains(@aria-label, 'Next')]"));
        while (status == false) {
          
            status = driver.getCurrentUrl().contains("?page_num=4");
            // list for winning teams having pct less than 0.400
            List<WebElement> winning_list = action.get_list_of_items(
                    By.xpath("//td[number(normalize-space(.) < 0.400) and contains(@class,'pct text-danger')]"));
            for (WebElement element : winning_list) {
                String winning_persentage = element.getText();
                String name = element.findElement(By.xpath("./preceding-sibling::td[@class= 'name']")).getText();
                String year = element.findElement(By.xpath("./preceding-sibling::td[@class= 'year']")).getText();
                long epcoch = action.get_epoch_time();
                teams.add(new HashMap<String, Object>() {
                    {
                        put("name", name);
                        put("year", year);
                        put("winning_percentage", winning_persentage);
                        put("epoch_time", epcoch);
                    }
                });
            }
            action.click(By.xpath("//a[contains(@aria-label, 'Next')]"));
        }
        // writing data to json file
        try {
            Assert.assertTrue(teams.size() > 0, "No data found to write into json file");
            objectMapper.writerWithDefaultPrettyPrinter()
                    .writeValue(new File("hockey-team-data.json"), teams);

            System.out.println("Data successfully written to JSON file.");

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error writing JSON file: " + e);

        }
    }

    @Test
    public void testCase02() {
        boolean status = false;
        List<HashMap<String, Object>> movies = new ArrayList<HashMap<String, Object>>();
        action.navigate_to_url("https://www.scrapethissite.com/pages/");
        Assert.assertTrue(driver.getCurrentUrl().contains("scrapethissite"), "URL Mismatch");
        action.click(By.xpath("//a[text()='Oscar Winning Films: AJAX and Javascript']"));
        List<WebElement> films_years_list = driver.findElements(By.xpath("//a[contains(text(),'201')]"));
        for (WebElement table_year_ : films_years_list) {
            table_year_.click();
            List<WebElement> films_list = action.get_list_of_items(By.xpath("//td[contains(@class,'film-title')]"));
            for (int i = 0; i < Math.min(5, films_list.size()); i++) {
                WebElement element = films_list.get(i);
                String film_name = element.getText();
                int year = Integer.parseInt(table_year_.getText().trim());
                int nominals = Integer
                        .parseInt(action.getTitleofResult(element, By.xpath("./following-sibling::td[contains(@class,'nominations')]")));
                int awards = Integer.parseInt(action.getTitleofResult(element, By.xpath("./following-sibling::td[contains(@class,'awards')]")));
                Boolean iswinner = action.get_win_status(element, By.xpath("./following-sibling::td[@class = 'film-best-picture']//i"));
             
                long epcoch = action.get_epoch_time();
                movies.add(new HashMap<String, Object>() {
                    {
                        put("film_name", film_name);
                        put("year", year);
                        put("nominations", nominals);
                        put("awords", awards);
                        put("is_winner", iswinner);
                        put("epoch_time", epcoch);
                    }
                });
            }
        }
        try {
            Assert.assertTrue(movies.size() > 0, "No data found to write into json file");
            objectMapper.writerWithDefaultPrettyPrinter()
                    .writeValue(new File("oscar-winner-data.json"), movies);

            System.out.println("Data successfully written to JSON file.");

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error writing JSON file: " + e);

        }
    }

    @AfterTest
    public void endTest() {
        driver.close();
        driver.quit();

    }
}