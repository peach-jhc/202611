package 不可变集合;

import java.util.ArrayList;
import java.util.Collections;

public class 知识点69 {
    public static void main(String[] args) {
        //count:统计
        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list, "吉航程", "是一个", "大帅逼");
        long count = list.stream().count();
        System.out.println(count);
    }
}
