public class x {
    public static void main(String[] args) {
        int x = 12345; // 可以更改为你想要判断的数
        int temp = x; // 保存原始数值
        int num = 0; // 保存倒序后的数值

        // 倒序数字
        while (x != 0) {
            int ge = x % 10; // 获取当前数的最后一位
            num = num * 10 + ge; // 将该位加到倒序后的数中
            x = x / 10; // 去掉当前数的最后一位
        }

        // 打印倒序后的数值和原始数值
        System.out.println("Reversed: " + num);
        System.out.println("Original: " + temp);

        // 判断是否回文数
        if (temp == num) {
            System.out.println(temp + " 是回文数。");
        } else {
            System.out.println(temp + " 不是回文数。");
        }
    }
}
