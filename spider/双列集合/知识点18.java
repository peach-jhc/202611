package 双列集合;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class 知识点18 {
    public static void main(String[] args) {
        //班里N个男生,0.7抽到女生 0.3抽到男生

        //分析:对于这种概率问题,可以先创建一个集合 往里面添加数字个数表示概率
        //然后打乱这个集合  随机抽取数数字 再从对于的数字抽取对于集合的元素
        int []arr={0,0,0,1,1,1,1,1,1,1};
        Random i=new Random();
        int i1 = i.nextInt(arr.length);
        int i3 = arr[i1];

        ArrayList<String> boylist=new ArrayList<>();
        ArrayList<String> girllist=new ArrayList<>();

        Collections.addAll(boylist,"吉航程","吉中华","吉培瑞");
        Collections.addAll(girllist,"吉妮妮","冯国梅","黄燕飞");

        if(i3==1){
            int i2 = i.nextInt(boylist.size());
            System.out.println(boylist.get(i2));
        }else if(i3==0){
            int i2 = i.nextInt(girllist.size());
            System.out.println(girllist.get(i2));
        }



    }
}
