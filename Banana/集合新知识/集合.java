package 集合新知识;

import java.util.ArrayList;

public class 集合 {
    public static void main(String[] args) {
        //创建集合的对象
        //集合是个容器 只能放引用数据类型 长度会自减 自增
        //泛型:限定集合中存储数据类型
        //JDK7之前ArrayList <String>list = new ArrayList<String>();

        //打印对象不是地址值,而是集合中存储数据内容
        //在暂时的时候会拿[]把所有数据进行包裹
        //也有索引
        ArrayList <String>list = new ArrayList<>();
        System.out.println(list);

        System.out.println("添加=================");
        //添加 add
        boolean result=list.add("ADC");
        System.out.println(result);
        System.out.println(list);


        System.out.println("添加=================");
        list.add("TOP");list.add("jug");
        System.out.println(list);


        System.out.println("删除=================");
        //删除 remove
        boolean result1=list.remove("millde");
        System.out.println(result1);
        System.out.println(list);


        System.out.println("删除用索引=================");
        //删除 用索引
        String str=list.remove(1);
        System.out.println(str);//被删除元素会返回的
        System.out.println(list);


        System.out.println("修改=================");
        //修改 set
       String result2= list.set(1,"TOP");
       System.out.println(result2);//被覆盖的会返回回来
       System.out.println(list);


       System.out.println("查询=================");
       //查询 get
        String result3=list.get(0);
        System.out.println(result3);
        System.out.println(list);


        System.out.println("遍历=================");
        //遍历
        for (int i = 0; i < list.size(); i++) {
            //i表示索引 list.get(i);每个元素
            String result4=list.get(i);
            System.out.println(result4);
        }
    }
}
