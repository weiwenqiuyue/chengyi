import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
public class BusinessLeave17 {
    public static void main(String[] args){
        String t[][]=new String[15][8];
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
        String expected, actual, result;
        System.out.println("17组");
        System.out.println("编号\t出差地\t联系电话\t开始日期\t结束日期\t出行方式\t同行人数\t当前日期\t预期输出\t实际输出\t测试结果");

        for (int i = 0; i <= 14; i++) {
            expected = t[i][7];
            try {
                actual = application(t[i][0], t[i][1], t[i][2], t[i][3], t[i][4], t[i][5], t[i][6]);
            } catch (ParseException e) {
                actual = "日期无效";
            }

            if (actual.equals(expected))
                result = "Passed";
            else
                result = "Failed";

            System.out.println("T" + (i + 1) + "\t" +
                    (t[i][0] == null ? "null" : t[i][0]) + "\t" +
                    t[i][1] + "\t" +
                    t[i][2] + "\t" +
                    t[i][3] + "\t" +
                    (t[i][4] == null ? "null" : t[i][4]) + "\t" +
                    t[i][5] + "\t" +
                    t[i][6] + "\t" +
                    expected + "\t" +
                    actual + "\t" +
                    result);
        }
    }

    public static String application(String location,String phonenum,String start,String end,String mode,String number,String current) throws ParseException{
        String msg="";
        if(!IsNull(location)){
            if(ValidPhoneNum(phonenum)){
                if(ValidSDate(start,current)&&ValidEDate(end,start)){
                    if(mode=="自驾"||mode=="火车"||mode=="飞机"){
                        if(ValidNum(number))
                            msg="提交申请";
                        else
                            msg="同行人数无效";
                    }else
                        msg="出行方式未选择";
                }else
                    msg="日期无效";
            }else
                msg="联系电话无效";
        }else
            msg="出差地无效";
        return msg;
    }
    public static boolean IsNull(String a){
        if(a!=null&&a.length()>0)
            return false;
        else
            return true;
    }
    public static boolean ValidPhoneNum(String num){
        String regex="^[0-9]{11}$";
        if(num.matches(regex))
            return true;
        else
            return false;
    }
    public static boolean ValidNum(String num){
        String regex="[0-9]+";
        if(num.matches(regex)&&Integer.valueOf(num)>0&&Integer.valueOf(num)<20)
            return true;
        else
            return false;
    }
    public static boolean ValidSDate(String s, String c) throws ParseException{

        Date start=new SimpleDateFormat("yyyy-MM-dd").parse(s);
        Date current=new SimpleDateFormat("yyyy-MM-dd").parse(c);

        if(start.after(current)==true)
            return true;
        else
            return false;
    }
    public static boolean ValidEDate(String e, String s) throws ParseException{

        Date start=new SimpleDateFormat("yyyy-MM-dd").parse(s);
        Date end =new SimpleDateFormat("yyyy-MM-dd").parse(e);
        Calendar c = Calendar.getInstance();
        c.setTime(start);
        c.add(Calendar.DAY_OF_MONTH, 30);
        Date deadline=c.getTime();

        if(end.after(start)==true&&end.before(deadline)==true)
            return true;

        else
            return false;
    }
}
