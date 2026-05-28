import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathFunctionsTest1 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\vikram\\Downloads\\chromedriver-win32 (4)\\chromedriver-win32\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("https://qatabs.ccbp.tech/");
        WebElement aboutbtnel = driver.findElement(By.xpath("//button[starts-with(@id,'about')]"));
        aboutbtnel.click();
        WebElement aboutContent = driver.findElement(By.xpath("//p[starts-with(@id,'about')]"));
        String actualcontent = aboutContent.getText();
        String expectedcontent = "Varanasi is one of the oldest living cities in the world. Its Prominence in Hindu mythology is virtually unrevealed. Mark Twain, the English author and literature, who was enthralled by the legend and sanctity of Benaras, once wrote, \"Benaras is older than history, older than tradition, older even than legend and looks twice as old as all of them put together\".";
        if(expectedcontent.equals(actualcontent)){
            System.out.println("About Content Matched");
        }else{
            System.out.println("Mismatch in the 'About' Content");
        }
        WebElement timetovisitbtnel = driver.findElement(By.xpath("//button[starts-with(@id,'timeToVisit')]"));
        timetovisitbtnel.click();
        WebElement TimetoVisitContent = driver.findElement(By.xpath("//p[starts-with(@id,'timeToVisit')]"));
        String actualcontent2 = TimetoVisitContent.getText();
        String expectedcontent2 = "October to March is the best time to visit Varanasi because most of the fairs here are held during this time of the year. Festivities begin with Diwali and continue to Dev Diwali celebrated on the 15th day from Diwali. In between, there is also Annakut. During this time, the ghats are lit with lights and diyas. Earthen lamps adorn the staircase of the ghats and are also afloat in the river. Firecrackers burn through the night, and it's a sight no one should miss.";
        if(expectedcontent2.equals(actualcontent2)){
            System.out.println("Time to Visit Content Matched");
        }else{
            System.out.println("Mismatch in the 'Time to Visit' Content");
        }
        WebElement Attractionbtnel = driver.findElement(By.xpath("//button[starts-with(@id,'attractions')]"));
        Attractionbtnel.click();
        WebElement AttractionsbtnContent = driver.findElement(By.xpath("//p[starts-with(@id,'attractions')]"));
        String actualcontent3 = AttractionsbtnContent.getText();
        String expectedcontent3 = "When visiting Varanasi, one comes across plenty of ghats, but among them, Dashashwamedh Ghat is said to be one of the oldest and most important. This ghat, leading to the Ganges, is located close to the famous old Vishwanath temple in Kashi (today’s Banaras). Another famous attraction is River Ganges which is the holiest river by the Hindus and many more.";
        if(expectedcontent3.equals(actualcontent3)){
            System.out.println("Attractions Content Matched");
        }else{
            System.out.println("Mismatch in the 'Attractions' Content");
        }
        driver.quit();

    }
}
