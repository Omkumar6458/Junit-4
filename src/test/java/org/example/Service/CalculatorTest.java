package org.example.Service;

import junit.framework.Assert;
import org.junit.*;

import java.util.Date;

public class CalculatorTest {

   int count = 0;
    @BeforeClass
    public static void init()
    {
        System.out.println("ALL TEST CASES ");
        System.out.println("STARTED TEST : "+ new Date());
    }

  @Before
  public void beforeEach()
  {
      System.out.println("******************** TEST CASE **********************");
      count =0;
  }

  @After
  public void afterEach()
  {
      System.out.println("******************************************************");
  }

    @Test
    public void addTwoTest()
    {
        System.out.println("TEST CASE ADD");
        for(int i=0;i<10;i++)
        {
            count = count+ i;
        }
        System.out.println(count);
     int result = Calculator.addTwo(3,6);


       int expected = 9;

        Assert.assertEquals(expected,result);

    }




    @Test
    public void productTwoTest()
    {

        System.out.println("TEST CASE PRODUCT ");
        for(int i=0;i<10;i++)
        {
            count = count+ i;
        }
        System.out.println(count);
        int result = Calculator.productTwo(2,4);

        int expected = 8;
        Assert.assertEquals(expected,result);

    }


    @Test
    public void divideTwoTest(){

        System.out.println("TEST CASE DIVIDE");
        for(int i=0;i<10;i++)
        {
            count = count+ i;
        }
        System.out.println(count);
        double result = Calculator.divideTwo(10,5);

        double expected = 2.0;

        Assert.assertEquals(expected,result);
    }

    @Test
    public void sumAnyNumberTest()
    {
        System.out.println("TEST CASE SUM-ANY NUMBER");
        int result = Calculator.sumAnyNo(1,2,3,4);
        int expected = 10;
        Assert.assertEquals(expected,result);

    }


    @AfterClass
    public static void cleanup()
    {
        System.out.println("TEST CASE AFTER ALL");
        System.out.println("END TEST CASE " + new Date());
    }

}
