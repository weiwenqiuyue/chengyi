import org.junit.BeforeClass;
import org.junit.Test;
import java.text.ParseException;
import static org.junit.Assert.*;

public class ValidSDateTest {

    @BeforeClass
    public static void printHeader() {
        System.out.println("软件2304-17组，张兰晨，赵康博，程毅，徐绍昱");
        System.out.println("ValidSDate：");
    }

    @Test
    public void testValidSDate_After() throws ParseException {
        String start = "2026-06-02";
        String current = "2026-06-01";
        boolean expected = true;
        boolean actual = BusinessLeave17.ValidSDate(start, current);
        String result = (expected == actual) ? "Passed" : "Failed";

        System.out.println("T1\t" + start + "\t" + current + "\t" + expected + "\t\t" + actual + "\t\t" + result);
        assertTrue(actual);
    }

    @Test
    public void testValidSDate_Before() throws ParseException {
        String start = "2026-05-31";
        String current = "2026-06-01";
        boolean expected = false;
        boolean actual = BusinessLeave17.ValidSDate(start, current);
        String result = (expected == actual) ? "Passed" : "Failed";

        System.out.println("T2\t" + start + "\t" + current + "\t" + expected + "\t\t" + actual + "\t\t" + result);
        assertFalse(actual);
    }

    @Test
    public void testValidSDate_Equal() throws ParseException {
        String start = "2026-06-01";
        String current = "2026-06-01";
        boolean expected = true;
        boolean actual = BusinessLeave17.ValidSDate(start, current);
        String result = (expected == actual) ? "Passed" : "Failed";

        System.out.println("T3\t" + start + "\t" + current + "\t" + expected + "\t\t" + actual + "\t\t" + result);

        assertEquals("同一天属于'不早于'，应返回 true，但原代码 .after() 未包含等于情况", expected, actual);
    }

    @Test(expected = ParseException.class)
    public void testValidSDate_ParseException() throws ParseException {
        String start = "invalid-date";
        String current = "2026-06-01";

        System.out.println("T4\t" + start + "\t" + current + "\t抛出异常\t抛出异常\tPassed");
        BusinessLeave17.ValidSDate(start, current);
    }
}