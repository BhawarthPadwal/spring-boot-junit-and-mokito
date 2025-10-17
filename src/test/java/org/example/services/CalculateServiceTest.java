package org.example.services;

import org.junit.*;

import java.util.Date;

public class CalculateServiceTest {

    @BeforeClass
    public static void init() {
        System.out.println("Before all test cases:");
        System.out.println("Started test: " + new Date());
    }

    @Before
    public void beforeEach() {
        System.out.println("Before each test case");
    }

    @Test
    public void addTwoNumbersTest() {
        System.out.println("Test: addTwoNumbersTest");
//        CalculatorService calculatorService = new CalculatorService();
//        int result = calculatorService.addTwoNumbers(18, 45);
        int result = CalculatorService.addTwoNumbers(18, 45);
        int expected = 63;
        Assert.assertEquals(expected, result);
    }

    @Test
    public void sumAnyNumbersTest() {
        System.out.println("Test: SumAnyNumbersTest");
        int result = CalculatorService.sumAnyNumbers(1,2,3,4,5);
        int expected = 1+2+3+4+5;
        Assert.assertEquals(expected, result);
    }

    @After
    public void afterEach() {
        System.out.println("After each test case");
    }

    @AfterClass
    public static void cleanUp() {
        System.out.println("After all test cases:");
        System.out.println("Ended test: " + new Date());
    }
}
