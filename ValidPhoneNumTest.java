import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

public class ValidPhoneNumTest {

    @BeforeClass
    public static void printHeader() {
        System.out.println("软件2304-17组，张兰晨，赵康博，程毅，徐绍昱");
        System.out.println("ValidPhoneNum：");
    }

    @Test
    public void testValidPhoneNum_NonNumeric() {
        String num = "1351234567c";
        boolean expected = false;
        boolean actual = BusinessLeave17.ValidPhoneNum(num);
        String result = (expected == actual) ? "Passed" : "Failed";

        System.out.println("T1\t" + num + "\t" + expected + "\t\t" + actual + "\t\t" + result);
        assertEquals(expected, actual);
    }

    @Test
    public void testValidPhoneNum_WrongLength() {
        String num = "1351234567";
        boolean expected = false;
        boolean actual = BusinessLeave17.ValidPhoneNum(num);
        String result = (expected == actual) ? "Passed" : "Failed";

        System.out.println("T2\t" + num + "\t\t" + expected + "\t\t" + actual + "\t\t" + result);
        assertEquals(expected, actual);
    }

    @Test
    public void testValidPhoneNum_WrongPrefix() {
        String num = "23512345678";
        boolean expected = false;
        boolean actual = BusinessLeave17.ValidPhoneNum(num);
        String result = (expected == actual) ? "Passed" : "Failed";

        System.out.println("T3\t" + num + "\t" + expected + "\t\t" + actual + "\t\t" + result);
        assertEquals("代码未校验以1开头", expected, actual);
    }

    @Test
    public void testValidPhoneNum_Valid() {
        String num = "13512345678";
        boolean expected = true;
        boolean actual = BusinessLeave17.ValidPhoneNum(num);
        String result = (expected == actual) ? "Passed" : "Failed";

        System.out.println("T4\t" + num + "\t" + expected + "\t\t" + actual + "\t\t" + result);
        assertEquals(expected, actual);
    }
}