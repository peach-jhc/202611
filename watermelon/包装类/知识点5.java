package 包装类;

import java.util.ArrayList;
import java.util.Scanner;

public class 知识点5 {
    public static void main(String[] args) {
        //练习题
        //键盘录入1-100之间的整数 且添加在集合中
        //直到集合中所有数据的和超过200停止

        //1.创建集合用来添加数据
        ArrayList<Integer>list = new ArrayList<>();
        //2.键盘录入数据添加在集合里
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("请输入一个整数");
            String numStr = sc.nextLine();
            int i = Integer.parseInt(numStr);
            if(i>100||i<1){
                System.out.println("当前数据不在1-100中");continue;
            }//添加在集合里  细节:集合里面只能是引用数据类型integer
            //i是int 这里触发了自动装箱
            list.add(i);
            //统计集合中所有数字的和
            int sum=getSum(list);
            if(sum>200){
                System.out.println("集合中所有的数据大于200");
                break;
            }
        }//验证
        int sum=0;
        for (int i = 0; i < list.size(); i++) {
            sum=sum+list.get(i);
        }
        System.out.println("集合里数字总和为"+sum);
    }

    private static int getSum(ArrayList<Integer> list) {
        int sum=0;
        for (int i = 0; i < list.size(); i++) {
            //i:索引 元素:list.get(i)
            sum=list.get(i)+sum;


        }return sum;
    }
}
