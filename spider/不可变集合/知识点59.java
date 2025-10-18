package 不可变集合;

import java.util.Arrays;

public class 知识点59 {
    public static void main(String[] args) {
        //数组获取Stream流
        //基本数据类型和引用数据类型都可以

        int []arr = {1,2,3,4,5,6,7,8,9};
        //用Arrays.Stream 获取流水线
        Arrays.stream(arr).forEach(s->System.out.print(s+" "));
        System.out.println("===========================");
        String[]arr1={"jhc","syg","d帅b"};
        Arrays.stream(arr1).forEach(s->System.out.print(s+" "));

    }
}
