import org.junit.Before;
import org.junit.Test;
import java.text.ParseException;
import static org.junit.Assert.*;

public class BusinessLeaveTest17 {
    private String[][] t = new String[15][8];

    @Before
    public void setUp() {
        t[0] = new String[]{null, "13512345678", "2026-6-11", "2026-6-20", "飞机", "2", "2026-6-1", "出差地无效"};
        t[1] = new String[]{"上海", "1351234567c", "2026-6-11", "2026-6-20", "飞机", "2", "2026-6-1", "联系电话无效"};
        t[2] = new String[]{"上海", "1351234567", "2026-6-11", "2026-6-20", "飞机", "2", "2026-6-1", "联系电话无效"};
        t[3] = new String[]{"上海", "23512345678", "2026-6-11", "2026-6-20", "飞机", "2", "2026-6-1", "联系电话无效"};
        t[4] = new String[]{"上海", "13512345678", "2026-5-31", "2026-6-10", "飞机", "2", "2026-6-1", "日期无效"};
        t[5] = new String[]{"上海", "13512345678", "2026-6-11", "2026-6-10", "飞机", "2", "2026-6-1", "日期无效"};
        t[6] = new String[]{"上海", "13512345678", "2026-6-11", "2026-7-12", "飞机", "2", "2026-6-1", "日期无效"};
        t[7] = new String[]{"上海", "13512345678", "2026-6-11", "2026-6-20", null, "2", "2026-6-1", "出行方式无效"};
        t[8] = new String[]{"上海", "13512345678", "2026-6-11", "2026-6-20", "自驾", "2.5", "2026-6-1", "同行人数无效"};
        t[9] = new String[]{"上海", "13512345678", "2026-6-11", "2026-6-20", "火车", "-2", "2026-6-1", "同行人数无效"};
        t[10] = new String[]{"上海", "13512345678", "2026-6-1", "2026-6-10", "自驾", "2", "2026-6-1", "提交申请"};
        t[11] = new String[]{"上海", "13512345678", "2026-6-11", "2026-6-11", "自驾", "2", "2026-6-1", "提交申请"};
        t[12] = new String[]{"上海", "13512345678", "2026-6-11", "2026-7-11", "自驾", "2", "2026-6-1", "提交申请"};
        t[13] = new String[]{"上海", "13512345678", "2026-6-11", "2026-6-20", "火车", "0", "2026-6-1", "提交申请"};
        t[14] = new String[]{"上海", "13512345678", "2026-6-11", "2026-6-20", "飞机", "1000", "2026-6-1", "提交申请"};
    }

    @Test
    public void testApplication() throws ParseException {
        int i = 14;
        String actual = BusinessLeave17.application(t[i][0], t[i][1], t[i][2], t[i][3], t[i][4], t[i][5], t[i][6]);
        assertEquals(t[i][7], actual);
    }

    @Test
    public void testIsNull() throws ParseException {
        int[] idx = {0, 7};
        for (int i : idx) {
            String actual = BusinessLeave17.application(t[i][0], t[i][1], t[i][2], t[i][3], t[i][4], t[i][5], t[i][6]);
            assertEquals(t[i][7], actual);
        }
    }

    @Test
    public void testValidPhoneNum() throws ParseException {
        for (int i = 1; i <= 3; i++) {
            String actual = BusinessLeave17.application(t[i][0], t[i][1], t[i][2], t[i][3], t[i][4], t[i][5], t[i][6]);
            assertEquals(t[i][7], actual);
        }
    }

    @Test
    public void testValidNum() throws ParseException {
        int[] idx = {8, 9, 13};
        for (int i : idx) {
            String actual = BusinessLeave17.application(t[i][0], t[i][1], t[i][2], t[i][3], t[i][4], t[i][5], t[i][6]);
            assertEquals(t[i][7], actual);
        }
    }

    @Test
    public void testValidSDate() {
        int[] idx = {4, 10};
        for (int i : idx) {
            try {
                String actual = BusinessLeave17.application(t[i][0], t[i][1], t[i][2], t[i][3], t[i][4], t[i][5], t[i][6]);
                assertEquals(t[i][7], actual);
            } catch (Exception e) {
                assertEquals("日期无效", t[i][7]);
            }
        }
    }

    @Test
    public void testValidEDate() throws ParseException {
        int[] idx = {5, 6, 11, 12};
        for (int i : idx) {
            String actual = BusinessLeave17.application(t[i][0], t[i][1], t[i][2], t[i][3], t[i][4], t[i][5], t[i][6]);
            assertEquals(t[i][7], actual);
        }
    }
}