import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

public class ValidNumTest {

    @BeforeClass
    public static void printHeader() {
        System.out.println("软件2304-17组，张兰晨，赵康博，程毅，徐绍昱");
        System.out.println("ValidNum：");
    }

    @Test
    public void testValidNum_NotInteger() {
        String num = "2.5";
        boolean expected = false;
        boolean actual = BusinessLeave17.ValidNum(num);
        String result = (expected == actual) ? "Passed" : "Failed";

        System.out.println("T1\t" + num + "\t\t" + expected + "\t\t" + actual + "\t\t" + result);
        assertFalse(actual);
    }

    @Test
    public void testValidNum_Negative() {
        String num = "-2";
        boolean expected = false;
        boolean actual = BusinessLeave17.ValidNum(num);
        String result = (expected == actual) ? "Passed" : "Failed";

        System.out.println("T2\t" + num + "\t\t" + expected + "\t\t" + actual + "\t\t" + result);
        assertFalse(actual);
    }

    @Test
    public void testValidNum_ZeroBoundary() {
        String num = "0";
        boolean expected = true;
        boolean actual = BusinessLeave17.ValidNum(num);
        String result = (expected == actual) ? "Passed" : "Failed";

        System.out.println("T3\t" + num + "\t\t" + expected + "\t\t" + actual + "\t\t" + result);
        assertEquals("0 是非负数，应返回 true", expected, actual);
    }

    @Test
    public void testValidNum_UpperBoundary() {
        String num = "20";
        boolean expected = true;
        boolean actual = BusinessLeave17.ValidNum(num);
        String result = (expected == actual) ? "Passed" : "Failed";

        System.out.println("T4\t" + num + "\t\t" + expected + "\t\t" + actual + "\t\t" + result);
        assertEquals("20 是非负整数，代码不应限制 < 20", expected, actual);
    }

    @Test
    public void testValidNum_Valid() {
        String num = "2";
        boolean expected = true;
        boolean actual = BusinessLeave17.ValidNum(num);
        String result = (expected == actual) ? "Passed" : "Failed";

        System.out.println("T5\t" + num + "\t\t" + expected + "\t\t" + actual + "\t\t" + result);
        assertTrue(actual);
    }
}