package org.example;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.example.Main.f1;
import static org.example.Main.f2;
import static org.example.Main.f3;
import static org.example.Main.f4IsHappy;
import static org.example.Main.f5Trans;
import static org.testng.Assert.*;

public class MainTest {

    @Test
    public void testHappyTrue() {
        //arrange
        int happyNumber = 123321;
        //act
        boolean result = f4IsHappy(happyNumber);
        //assert
        assertTrue(result);
    }

    @Test
    public void testHappyFalse() {
        //arrange
        int notHappyNumber = 123456;

        //act
        boolean result = f4IsHappy(notHappyNumber);

        //assert
        assertFalse(result);
    }
    @DataProvider
    public Object[][] data1() {
        return new Object[][]{
                {10, 2, "1010"},
                {10, 8, "12"},
                {10, 16, "A"},
                {255, 16, "FF"},
                {1024, 16, "400"},
                {31, 16, "1F"}
        };
    }

    @Test(dataProvider = "data1", groups = {"mass"})
    public void testPer(int number, int base, String rezPr) {
        //arrange
        String rez;
        //act
        rez = f5Trans(number, base);
        //assert
        assertEquals(rez, rezPr);
    }



    @Test(groups = {"func"})
    public void testF3() {
        //ARRANGE
        final int h = 12;
        final double t = 1.564921;
        double rez;
        //act
        rez = f3(h);
        //assert
        assertEquals(rez, t, 1e-6);
        }


    @DataProvider
    public Object[][] testData() {
        return new Object[][]{
                // x, y, z, expectedA, expectedB
                {1.0f, 2.0f, 3.0f, 3.097155, 9.935787},

        };
    }

    @Test(dataProvider = "testData" , groups = {"mass", "func"})
    public void testF1(float x, float y, float z, double expectedA, double expectedB) {
        //arrange
        double[] result;

        // ACT
        result = f1(x, y, z);

        // ASSERT
        assertEquals(result[0], expectedA, 1e-6);
        assertEquals(result[1], expectedB, 1e-6);
    }


    @DataProvider(name = "2TestData")
    public Object[][] provideTestData() {
        return new Object[][]{
                // x, expectedResult
                {5, 4.081138},

        };
    }

    @Test(dataProvider = "2TestData" , groups = {"func"})
    public void testF2(int x, double expectedResult) {
        // ACT
        double actualResult = f2(x);

        // ASSERT
        assertEquals(actualResult, expectedResult, 1e-6);

    }

    @Test(expectedExceptions = IllegalArgumentException.class , groups = {"proverka"})
    public void testNotF2() {
        //arrange
        int x = 3;
        //act
        Main.f2(x);
    }

    @Test(expectedExceptions = IllegalArgumentException.class , groups = {"proverka"})
    public void testNotf2_2() {
        //arrange
        int x = -1;
        //act
        Main.f2(x);
    }

    @Test(expectedExceptions = IllegalArgumentException.class , groups = {"proverka"})
    public void testNotf3() {
        //arrange
        int h = -1;
        //act
        Main.f3(h);
    }




}






