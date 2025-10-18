package 练习题;

public class 综合练习题2 {
    public static void main(String[] args) {
        //判断101-200之间有好多质数且输出他们
        //质数只能被1和他本身整除

        //首先要遍历出101--200
        //再让他取模1---他本身-1!=0,如果成立它是质数 反之

        int count=0;
        for (int i =101; i <= 200; i++) {
            //i是101-201的每个数
            boolean flag=true;//默认每个数都是质数
            for (int j =2; j <i; j++) {
                //j是2-200的每个数

                if(i%j==0){flag=false;break;}//break跳出内循环的

            }if(flag){
                System.out.println(i+"是一个质数");
                count++;
            }


        }
        System.out.println("101-200一共有"+count+"个质数");
    }
}
