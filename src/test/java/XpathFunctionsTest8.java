import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class XpathFunctionsTest8 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\vikram\\Downloads\\chromedriver-win32 (4)\\chromedriver-win32\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("https://qaappstore.ccbp.tech");
        WebElement socialbtnel = driver.findElement(By.xpath("//button[text()='Social']"));
        socialbtnel.click();
        List<WebElement> appsCount = driver.findElements(By.xpath("//li[@class='app-item']"));
        int expectedcount = 10;
        if(appsCount.size() == expectedcount){
            System.out.println("Social apps count is correct");
        }else{
            System.out.println("Social apps count is incorrect");
        }

        WebElement gamesbtnel = driver.findElement(By.xpath("//button[text()='Games']"));
        gamesbtnel.click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@class='apps-list']")));
        List<WebElement> appscount2 = driver.findElements(By.xpath("//li[@class='app-item']"));
        int expectedcount2 = 10;
        if(appscount2.size() == expectedcount2){
            System.out.println("Gaming apps count is correct");
        }else{
            System.out.println("Gaming apps count is incorrect");
        }

        WebElement newsbtnel = driver.findElement(By.xpath("//button[text()='News']"));
        newsbtnel.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@class='apps-list']")));
        List<WebElement> appscount3 = driver.findElements(By.xpath("//li[@class='app-item']"));
        int expectedcount3 = 10;
        if(appscount3.size() == expectedcount3){
            System.out.println("news apps count is correct");
        }else{
            System.out.println("news apps count is incorrect");
        }

        WebElement foodbtnel = driver.findElement(By.xpath("//button[text()='Food']"));
        foodbtnel.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@class='apps-list']")));
        List<WebElement> appscount4 = driver.findElements(By.xpath("//li[@class='app-item']"));
        int expectedcount4 = 10;
        if(appscount4.size() == expectedcount4){
            System.out.println("Food apps count is correct");
        }else{
            System.out.println("Food apps count is incorrect");
        }

        newsbtnel.click();
        WebElement searchel = driver.findElement(By.xpath("//input[@class='search-input']"));
        searchel.clear();
        searchel.sendKeys("news");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@class='apps-list']")));
        List<WebElement> appscount5 = driver.findElements(By.xpath("//li[@class='app-item']"));
        int expectedcount5 = 7;
        if(appscount5.size() == expectedcount5){
            System.out.println("News apps count is correct");
        }else{
            System.out.println("News apps count is incorrect");
        }

        boolean allContainnews = true;
        for (WebElement el : appscount5) {
            if (!el.getText().toLowerCase().contains("news")) {
                allContainnews = false;
                break;
            }
        }
        if(allContainnews){
            System.out.println("Search results for 'news':");
            for(WebElement el : appscount5){
                System.out.println(el.getText());
            }
            System.out.println();
        }else{
            System.out.println("Search functionality is not as expected");
        }
    driver.quit();
    }
}
