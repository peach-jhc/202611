package 不可变集合;

import java.util.ArrayList;
import java.util.Collections;
import java.util.function.Consumer;

public class 知识点67 {
    public static void main(String[] args) {
        //Stream流的终结方法
        //forEach:遍历
        //count:统计
        //toArray():收集数据流中的数据 放在数组中
        //collect:收集数据流中的数据 放在集合中

        //toArray():收集数据流中的数据 放在数组中
        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list, "吉航程", "是一个", "大帅逼");
        //Consumer的泛型就是流中的数据类型
        //accept方法的形参s:依次表示流里面的每一个数据
        //accept方法体:对每一个数据的处理操作(我这里是打印)
        list.stream().forEach(new Consumer<String>() {
            @Override
            public void accept(String s) {
                System.out.println(s);
            }
        });
        //改Lambda
        list.stream().forEach(s -> System.out.println(s));

    }
}
