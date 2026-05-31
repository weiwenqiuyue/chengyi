import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

public class IsNullTest {

    // 在所有测试方法执行前，先打印一次表头
    @BeforeClass
    public static void printHeader() {
        System.out.println("软件2304-17组，张兰晨，赵康博，程毅，徐绍昱");
        System.out.println("IsNull：");

    }

    @Test
    public void testIsNull_NullString() {
        String s = null;
        boolean expected = true;
        boolean actual = BusinessLeave17.IsNull(s);
        String result = (expected == actual) ? "Passed" : "Failed";
        System.out.println("T1\t" + s + "\t\t" + expected + "\t\t" + actual + "\t\t" + result);
        assertTrue(actual);
    }

    @Test
    public void testIsNull_EmptyString() {
        String s = "";
        boolean expected = true;
        boolean actual = BusinessLeave17.IsNull(s);
        String result = (expected == actual) ? "Passed" : "Failed";
        System.out.println("T2\t\"\"\t\t" + expected + "\t\t" + actual + "\t\t" + result);

        assertTrue(actual);
    }

    @Test
    public void testIsNull_ValidString() {
        String s = "上海";
        boolean expected = false;
        boolean actual = BusinessLeave17.IsNull(s);
        String result = (expected == actual) ? "Passed" : "Failed";
        System.out.println("T3\t" + s + "\t\t" + expected + "\t\t" + actual + "\t\t" + result);

        assertFalse(actual);
    }
}