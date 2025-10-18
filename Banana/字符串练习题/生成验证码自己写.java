package 字符串练习题;

import java.util.Random;

public class 生成验证码自己写 {
    public static void main(String[] args) {
        //生成验证码 可以大写小写数字
        //长度5,字母四个 数字一个 位置随机

        //把大小写放入数组里面 随机获得四次 生成随机数 拼接
        char[] arr = {
                'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z',
                'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'
        };
        Random rand = new Random();
        int num=rand.nextInt(0,10);
        char[] newArr = new char[4];
        for (int i = 0; i < 4; i++) {
            int inx = rand.nextInt(arr.length);
            newArr[i] = arr[inx];
        }String str=new String(newArr);
        System.out.println(str);
        String str1=str+num;
        System.out.println(str1);
        char[]arr1=str1.toCharArray();

        for (int i = 0; i < arr1.length; i++) {
            int num1=rand.nextInt(arr1.length);
            char x=arr1[i];
            arr1[i]=arr1[num1];
            arr1[num1]=x;
        }String yzm=new String(arr1);
        System.out.println(yzm);

}
}
