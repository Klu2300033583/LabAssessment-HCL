import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Verifyurl {
    public static void main(String[] args) {
        System.out.println("verification of amazon url");

        WebDriver driver;

        WebDriverManager.edgedriver().setup();
        driver = new EdgeDriver();

        driver.get("https://www.amazon.in");

        driver.close();
    }
}
