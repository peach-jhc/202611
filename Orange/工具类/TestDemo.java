package 工具类;

public class TestDemo {
    public static void main(String[] args) {
        //测试工具类的两个方法是否正确
        int[]arr={100,99,98,97,96,94,95,48,78,61,84,84,51,94,97};
        String s = ArrayUtil.printArray(arr);
        System.out.println(s);

        double average = ArrayUtil.getAverage(arr);
        System.out.println(average);

    }
}
