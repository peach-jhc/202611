package 不可变集合;

import java.util.stream.Stream;

public class 知识点61 {

    public static void main(String[] args) {
        //数组也可以用零散的方式获取数据流

        //but

        int[]arr={1,2,3,4,5,6,7,8,9};//基本数据类型
        String[]arr1={"吉航程"};//引用数据类型
        Stream.of(arr1).forEach(System.out::println);//引用没问题
        Stream.of(arr).forEach(System.out::println);//基本是数组地址值

        //细节:
        //方法的形参是可变参数 可以传递零星数据 也可以传递数据
        //引用数据类型没问题
        //但是数组如果是基本数据类型会把整个数组当成一个元素方法数据流中
    }
}
