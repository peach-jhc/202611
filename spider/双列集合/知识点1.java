package 双列集合;

import java.util.HashMap;
import java.util.Map;

public class 知识点1 {
    public static void main(String[] args) {
        //双列集合
        /*
        一次添加一对 一个键一个值 键不能重复 值可以
        一一对应的关系,每个键只能找到自己的值 键值对Entry

        Map是双列集合的顶层接口,它的功能是全部双列集合继承使用的
        put()添加
        remove()删除
        clear()清空
        containsKey()判断键包含吗
        containsValue()判断值包含么
        isEmpty()判断为空么
        size()获取长度
     */
        //1.创建Map对象
        //添加/覆盖
        //细节:在添加数据的时候,如果键不存在,那么直接把键值对对象添加在Map集合中,方法返回null
        //如果键存在,那么会把原有的键值对对象覆盖,会把覆盖的值进行返回
        Map<String, String> m= new HashMap<>();
        System.out.println("--put()添加--");
        m.put("郭靖","黄蓉");
        m.put("韦小宝", "沐剑屏");
        m.put("杨过","小龙女");
        System.out.println(m.put("韦小宝", "双儿"));//返回覆盖的沐剑屏
        System.out.println(m);

        System.out.println("\n\n");

        System.out.println("--remove()删除--");
        String 郭靖 = m.remove("郭靖");//值进行返回
        System.out.println(郭靖);
        System.out.println(m);

        System.out.println("\n\n");

        System.out.println("--clear()清空--");
        m.clear();
        System.out.println(m);


        System.out.println("\n\n");
        System.out.println("-- contains()判断键包含吗,包含true反之--");
        m.put("郭靖","黄蓉");
        boolean b = m.containsKey("郭靖");
        System.out.println(b);//true
        boolean b1 = m.containsValue("小龙女");
        System.out.println(b1);//false



        System.out.println("\n\n");
        System.out.println("-- isEmpty()判断为空么,空为true反之--");
        boolean a = m.isEmpty();
        System.out.println(a);//false




        System.out.println("\n\n");
        System.out.println("--size()获取长度--");
        int n = m.size();
        System.out.println(n);//1
    }
}
