package objects;

import java.util.Objects;

public class 知识点1 {
    public static void main(String[] args) {
        //objects是一个工具类,提供了一些方法去完成一些功能

        //equals:先做非空判断 再比较对象 (用原来的万一对象是个空诶 再调用equals运行有问题)
        //insNull:判断对象是否为null,是的话返回true,反之
        //noNull:判断对象是否为null,和isNull相反

        student s1=null;
        student s2=new student("吉航程",23);
        //判断s1s2是否相同哦给
       /* if(s1!=null){
            System.out.println(s1.equals(s2));
        }else{
            System.out.println("调用者是Null啊");
        }*/
        System.out.println(Objects.equals(s1, s2));//直接干flase回来了
        //细节:objects.equals();
        //方法的底层会判断s1是否为null,如果是null直接返回false
        //如果不为null 再用s1调用equals方法
        //如果没重写 比较地址值 如果重写 比较对象的属性值了
    }
}
