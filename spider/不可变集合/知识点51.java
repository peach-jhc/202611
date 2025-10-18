package 不可变集合;

import java.util.Map;
import java.util.Set;

public class 知识点51 {
    public static void main(String[] args) {
        //Map的不可变集合
        //细节:键是不能重复的
        //Map里面的of方法参数有上限,最多10对
        //因为形参不能有两个可变参数

        Map<String, String> map = Map.of("吉航程", "冯国梅", "杨过", "小龙女");

        Set<String> keys = map.keySet();
        for (String key : keys) {
            String value = map.get(key);
            System.out.println(key + "=" + value);
        }
        System.out.println("..........................");
        Set<Map.Entry<String, String>> entries = map.entrySet();
        for (Map.Entry<String, String> entry : entries) {
            System.out.println(entry.getKey() + "=" + entry.getValue());
        }
    }
}
