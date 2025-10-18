package 测试题;

public class 测试题和尚比身高 {
    public static void main(String[] args) {
        int 和尚一 = 150;
        int 和尚二 = 182;
        int 和尚三 = 210;
        int 最高和尚=和尚一>和尚二?和尚一:和尚二;
        int 最最高和尚=最高和尚>和尚三?最高和尚:和尚三;
        System.out.println(最最高和尚);

    }
}
