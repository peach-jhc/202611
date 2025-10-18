package 不可变集合;

import java.util.stream.Stream;

public class 知识点60 {
    public static void main(String[] args) {
        //一堆零星的同类数据

        //基本数据类型和引用数据类型都可以
        Stream.of(1,2,3,4,5,6,7,8,9,"吉航程").forEach(x -> System.out.print(x));
        Stream.of("吉航程").forEach(x -> System.out.println(x));
    }
}
