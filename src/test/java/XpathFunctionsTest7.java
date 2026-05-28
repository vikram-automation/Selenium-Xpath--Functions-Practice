import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class XpathFunctionsTest7 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\vikram\\Downloads\\chromedriver-win32 (4)\\chromedriver-win32\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("https://qadest.ccbp.tech");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@class='destinations-list']")));
        List<WebElement> destinationpagelist = driver.findElements(By.xpath("//li[@class='destination-item']"));
        int expectedcount = 12;
        if(destinationpagelist.size()== expectedcount){
            System.out.println("Destinations count is correct " + destinationpagelist.size());
        }else{
            System.out.println("Destinations count is incorrect");
        }
        WebElement inputfeiled = driver.findElement(By.xpath("//input[@class='search-input']"));
        inputfeiled.sendKeys("io");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@class='destinations-list']")));
        List<WebElement> destinationpagelist2 = driver.findElements(By.xpath("//li[@class='destination-item']"));
        int expectedcount2 = 4;
        if(destinationpagelist2.size() == expectedcount2){
            System.out.println("Destinations count is correct " + destinationpagelist2.size());
        }else{
            System.out.println("Destinations count is incorrect");
        }
        boolean allContainIO = true;
        for (WebElement el : destinationpagelist2) {
            if (!el.getText().toLowerCase().contains("io")) {
                allContainIO = false;
                break;
            }
        }
        if (allContainIO) {
            System.out.println("Search Result for 'io':");
            for (WebElement el : destinationpagelist2) {
                System.out.println(el.getText());
            }
            System.out.println();
        } else {
            System.out.println("Search functionality is not as expected");
        }
        inputfeiled.clear();
        inputfeiled.sendKeys("ion");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@class='destinations-list']")));
        List<WebElement> destinationpagelist3 = driver.findElements(By.xpath("//li[@class='destination-item']"));
        int expectedcount3 = 3;
        if(destinationpagelist3.size() == expectedcount3){
            System.out.println("Destinations count is correct");
        }else{
            System.out.println("Destinations count is incorrect");
        }
        boolean allcontainIon = true;
        for(WebElement el : destinationpagelist3) {
            if (!el.getText().toLowerCase().contains("ion")){
                allcontainIon = false;
                break;
            }
        }
        if (allcontainIon) {
            System.out.println("Search Result for 'ion':");
            for (WebElement el : destinationpagelist3) {
                System.out.println(el.getText());
            }
            System.out.println();
        } else {
            System.out.println("Search functionality is not as expected");
        }

    driver.quit();

    }
}
