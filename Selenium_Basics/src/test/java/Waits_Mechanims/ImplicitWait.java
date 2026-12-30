package Waits_Mechanims;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ImplicitWait
{
    public static void main(String a[]) {
        WebDriver driver = new ChromeDriver();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3000));

        driver.manage().window().maximize();

        driver.get("file:///C:/Users/chaitanya%20kumar/OneDrive/Desktop/nsr/index.html");

        //locating by id
        WebElement username=driver.findElement(By.id("username"));

        username.sendKeys("chaitu");

        //locating by name
        WebElement password=driver.findElement(By.name("password"));

        password.sendKeys("chaitu@123");

        //locating by id
        WebElement loginBtn=driver.findElement(By.id("loginBtn"));

        loginBtn.click();

        WebElement students=driver.findElement(By.linkText("Students"));

        students.click();

        //locating by cssselector
        WebElement log_clicked=driver.findElement(By.xpath("//*[@id=\"loginMessage\"]"));

        if(log_clicked.isDisplayed())
        {
            System.out.println("Login button is clicked");
        }
        else
        {
            System.out.println("Login button is not clicked");
        }

        WebElement std_name=driver.findElement(By.id("studentName"));

        std_name.sendKeys("chaitanya kumar");

        WebElement std_roll_num=driver.findElement(By.id("rollNumber"));

        std_roll_num.sendKeys("23761A0568");

        //locating by xpath
        WebElement email=driver.findElement(By.xpath("//*[@id=\"studentEmail\"]"));

        email.sendKeys("chaitukumar801@gmail.com");

        //select drop down
        Select dropdown=new Select(driver.findElement(By.xpath("//*[@id=\"department\"]")));

        dropdown.selectByVisibleText("ECE");

        //xpath
        WebElement gender=driver.findElement(By.xpath("//*[@id=\"studentForm\"]/label[6]/input"));

        //checking wheather the button is selected or not
        if(!gender.isSelected())
        {
            gender.click();
        }
        else
        {
            System.out.println("Button is already selected");
        }

        WebElement confirm_box=driver.findElement(By.xpath("//*[@id=\"terms\"]"));

        confirm_box.click();

        WebElement submit=driver.findElement(By.id("saveStudentBtn"));

        submit.click();

    }
}
