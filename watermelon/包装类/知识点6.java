package 包装类;

import java.util.Scanner;

public class 知识点6 {
    public static void main(String[] args) {
        //实现自己的parseInt方法的效果,将字符串形式的数据转成整数
        //要求:字符串里只能是数字 最少一位 最多10位 0不能开头

      //1.定义字符串
        System.out.println("请输入字符串");
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        //校验字符串
        if(str.matches("[1-9][0-9]{0,9}")){
        int integer = Integer.parseInt(str);
            System.out.println(integer+1);
        }else{
            System.out.println("输入的字符串有误呢");
        }
















    }
}
