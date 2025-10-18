package 测试题;

public class 测试题求和二 {
    public static void main(String[] args) {
        //求1-100偶数和
        //分析 获得1-100每个数 挑出偶数 累加求和
        int sum=0;
        for(int x=1; x<=100; x++){
            if(x%2==0){sum=sum+x;}

        }
        System.out.println(sum);
    }
}
