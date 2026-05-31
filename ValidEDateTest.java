import org.junit.BeforeClass;
import org.junit.Test;
import java.text.ParseException;
import static org.junit.Assert.*;

public class ValidEDateTest {

    @BeforeClass
    public static void printHeader() {
        System.out.println("软件2304-17组，张兰晨，赵康博，程毅，徐绍昱");
        System.out.println("ValidEDate方法：");
    }

    @Test
    public void testValidEDate_EndBeforeStart() throws ParseException {
        String end = "2026-06-10";
        String start = "2026-06-11";
        boolean expected = false;
        boolean actual = BusinessLeave17.ValidEDate(end, start);
        String result = (expected == actual) ? "Passed" : "Failed";

        System.out.println("T1\t" + end + "\t" + start + "\t" + expected + "\t\t" + actual + "\t\t" + result);
        assertFalse(actual);
    }

    @Test
    public void testValidEDate_Exceeds30Days() throws ParseException {
        String end = "2026-07-12";
        String start = "2026-06-11";
        boolean expected = false;
        boolean actual = BusinessLeave17.ValidEDate(end, start);
        String result = (expected == actual) ? "Passed" : "Failed";

        System.out.println("T2\t" + end + "\t" + start + "\t" + expected + "\t\t" + actual + "\t\t" + result);
        assertFalse(actual);
    }

    @Test
    public void testValidEDate_SameDayBoundary() throws ParseException {
        String end = "2026-06-11";
        String start = "2026-06-11";
        boolean expected = true; // 流程图要求：不早于，同一天应该合法
        boolean actual = BusinessLeave17.ValidEDate(end, start);
        String result = (expected == actual) ? "Passed" : "Failed";

        System.out.println("T3\t" + end + "\t" + start + "\t" + expected + "\t\t" + actual + "\t\t" + result);
        assertEquals("同一天属于不早于，应返回 true", expected, actual);
    }

    @Test
    public void testValidEDate_Exactly30DaysBoundary() throws ParseException {
        String end = "2026-07-11";
        String start = "2026-06-11";
        boolean expected = true;
        boolean actual = BusinessLeave17.ValidEDate(end, start);
        String result = (expected == actual) ? "Passed" : "Failed";

        System.out.println("T4\t" + end + "\t" + start + "\t" + expected + "\t\t" + actual + "\t\t" + result);
        assertEquals("刚好第30天属于不超出，应返回 true", expected, actual);
    }

    @Test
    public void testValidEDate_ValidRange() throws ParseException {
        String end = "2026-06-20";
        String start = "2026-06-11";
        boolean expected = true;
        boolean actual = BusinessLeave17.ValidEDate(end, start);
        String result = (expected == actual) ? "Passed" : "Failed";

        System.out.println("T5\t" + end + "\t" + start + "\t" + expected + "\t\t" + actual + "\t\t" + result);
        assertTrue(actual);
    }

    @Test(expected = ParseException.class)
    public void testValidEDate_ParseException() throws ParseException {
        // T6: 异常情况测试
        String end = "invalid-date";
        String start = "2026-06-11";

        System.out.println("T6\t" + end + "\t" + start + "\t抛出异常\t抛出异常\tPassed");
        BusinessLeave17.ValidEDate(end, start);
    }
}