package TestNG_Demo;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class TestDemo1
{
    WebDriver driver;
    //priority attribute specifies the order of execution
    @Test(priority = 1)
    void m1()
    {
        System.out.println("This is m1 method..");
    }
    @Test(priority = 2)
    void m2()
    {
        System.out.println("This is m2 method..");
    }
    @Test(priority = 2)
    void m3()
    {
        System.out.println("This is m3 method..");
    }
    @Test(priority = 4)
    void m4()
    {
        System.out.println("This is m4 method..");
    }
}