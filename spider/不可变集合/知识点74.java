package 不可变集合;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class 知识点74 {
    public static void main(String[] args) {
        //创建一个ArrayList集合,添加以下字符,字符中前面是姓名,后面是年纪
        //吉航程,23
        //保留大于24岁的人 且将结果收集在map集合中 姓名为键 年龄为值

        ArrayList<String> list = new ArrayList<String>();
        Collections.addAll(list,"吉航程,23","奥巴马,70","特朗普,90","小布什,100");
        Map<String, Integer> collect = list.stream().filter(s -> Integer.parseInt(s.split(",")[1]) > 23).collect(Collectors.toMap(k -> k.split(",")[0], v ->Integer.parseInt(v.split(",")[1])));
        System.out.println(collect);
    }
}
