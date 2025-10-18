package 双列集合;

import java.util.*;

public class 知识点20 {
    public static void main(String[] args) {
        //需求:定义一个Map集合,键表示省份province名称,值表示城市city
        //添加完成后遍历格式如下
        //江苏省:南京市,扬州市,常州市...

        //1.创建Map集合
        HashMap<String, ArrayList<String>> map = new HashMap<>();

        ArrayList<String> sichuan = new ArrayList<>();
        ArrayList<String> guangdong = new ArrayList<>();
        ArrayList<String> jiangsu = new ArrayList<>();

        Collections.addAll(sichuan,"成都市", "绵阳市", "德阳市", "乐山市", "宜宾市");
        Collections.addAll(guangdong,"广州市", "深圳市", "珠海市", "佛山市", "东莞市");
        Collections.addAll(jiangsu,"南京市", "苏州市", "无锡市", "常州市", "徐州市");

        map.put("四川",sichuan);
        map.put("广东",guangdong);
        map.put("江苏",jiangsu);

        Set<Map.Entry<String, ArrayList<String>>> entries = map.entrySet();
        for (Map.Entry<String, ArrayList<String>> entry : entries) {
            String key = entry.getKey();
            StringJoiner sj = new StringJoiner(",");
            for (String city : entry.getValue()) {
                sj.add(city);
            }
            System.out.println(key+":"+sj);

        }
    }
}