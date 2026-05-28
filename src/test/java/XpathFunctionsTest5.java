import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class XpathFunctionsTest5 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\vikram\\Downloads\\chromedriver-win32 (4)\\chromedriver-win32\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("https://qacartpage.ccbp.tech/");
        WebElement inputfeiledel = driver.findElement(By.xpath("//input[contains(@type,'text')]"));
        inputfeiledel.sendKeys("pencil");
        WebElement addbtnel = driver.findElement(By.xpath("//button[text()='Add']"));
        addbtnel.click();
        inputfeiledel.clear();
        inputfeiledel.sendKeys("mobile");
        addbtnel.click();
        inputfeiledel.clear();
        inputfeiledel.sendKeys("shoes");
        addbtnel.click();
        List<WebElement> cartitems = driver.findElements(By.xpath("//li[starts-with(@id,'cart-item')]"));
        if(cartitems.size() == 3){
            System.out.println("Cart items count is correct");
        }else{
            System.out.println("Cart items count is not correct");
        }
        String[] expectedOrder = {"pencil", "mobile", "shoes"};
        boolean isOrderCorrect = true;
        for (int i = 0; i < cartitems.size(); i++) {
            String actualItemName = cartitems.get(i).getText().trim();
            if (!actualItemName.equalsIgnoreCase(expectedOrder[i])) {
                isOrderCorrect = false;
                break;
            }
        }
        if (isOrderCorrect) {
            System.out.println("Items are in the correct order");
        } else {
            System.out.println("Items are not in the correct order");
        }



    }
}
