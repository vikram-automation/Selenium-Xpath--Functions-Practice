import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathFunctionsTest6 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\vikram\\Downloads\\chromedriver-win32 (4)\\chromedriver-win32\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("https://qaspliceplygr.ccbp.tech/");
        WebElement inputfeiledel1 = driver.findElement(By.xpath("//input[starts-with(@id,'startIndex')]"));
        inputfeiledel1.sendKeys("2");
        WebElement inputfeiledel2 = driver.findElement(By.xpath("//input[starts-with(@id,'deleteCount')]"));
        inputfeiledel2.sendKeys("0");
        WebElement inputfeiledel3 = driver.findElement(By.xpath("//input[starts-with(@id,'itemToAdd')]"));
        inputfeiledel3.sendKeys("pen");
        WebElement slicebtnel = driver.findElement(By.xpath("//button[text()='Splice']"));
        slicebtnel.click();
        WebElement updatedarrayel = driver.findElement(By.xpath("//span[starts-with(@id,'updated')]"));
        String actualtext = updatedarrayel.getText();
        String expectedtext = "[1,7,\"pen\",3,1,0,20,77]";
        if(expectedtext.equals(actualtext)){
            System.out.println("Updated Array: <updatedArray>");
        }else{
            System.out.println("Array not updated as expected");
        }
        driver.quit();

    }
}
