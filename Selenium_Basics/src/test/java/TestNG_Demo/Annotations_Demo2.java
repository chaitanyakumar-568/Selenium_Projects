
package TestNG_Demo;

import org.testng.annotations.*;

public class Annotations_Demo2
{

    @AfterTest
    void aftertest()
    {
        System.out.println("After test");
    }
    @AfterClass
    void afterclass()
    {
        System.out.println("After class");
    }
    @AfterMethod
    void aftertestmethod()
    {
        System.out.println("After test method");
    }
    @Test(priority = 2)
    void testmethod2()
    {
        System.out.println("This is testmethod 2");
    }

}
