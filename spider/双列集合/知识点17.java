package 双列集合;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class 知识点17 {
    public static void main(String[] args) {
        //班上有N个学生
        //实现随机点名
        //1.创建集合
        ArrayList<String> list = new ArrayList<String>();
        //2.添加学生信息
        Collections.addAll(list,"吉航程","冯国梅","吉妮妮","黄燕飞","吉中华","吉培瑞");
        //3.随机抽取
        Random r = new Random();
        int i = r.nextInt(list.size());
        System.out.println(list.get(i));

        //第二招 利用shuffle打乱集合 再获取每第一个
        Collections.shuffle(list);
        System.out.println(list.get(0));


    }
}


