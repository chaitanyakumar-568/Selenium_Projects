package TestNG_Demo;

import org.testng.annotations.*;

public class Annotations_Demo1
{
    @BeforeTest
    void beforetest()
    {
        System.out.println("before test");
    }
    @BeforeClass
    void beforeclass()
    {
        System.out.println("Before class");
    }


    @BeforeMethod
    void beforetestmethod()
    {
        System.out.println("Before test method");
    }

    @Test(priority = 1)
    void testmethod1()
    {
        System.out.println("This is testmethod 1");
    }

}