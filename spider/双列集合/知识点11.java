package 双列集合;

import java.security.Key;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.TreeMap;

public class 知识点11 {
    public static void main(String[] args) {
        //需求: 字符串"aababcabcdabcde"
        //请统计每个字符出现的次数,且按照格式输出它们
        //格式:a(5)b(4)c(4)d(2)e(1)

        //思路 提到统计 统计内容不多用计数器思想
        //统计内容多用map
        //只统计不排序:HashMap
        //统计和排序:TreeMap

        //键 表示内容
        //值 表示次数

        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个只包含大小写字母的字符串");
        ArrayList<String>list = new ArrayList<>();
        TreeMap<String, Integer> map = new TreeMap<>();

        while (true) {
            String x = sc.nextLine();
            if(x.matches("[a-zA-Z]*")){
                System.out.println("符合要求");
                for (int i = 0; i < x.length(); i++) {
                   list.add(x.charAt(i) + "");
                }
                for (String string : list) {
                    if (!map.containsKey(string)) {
                        map.put(string, 1);
                    }else{
                        int i=map.get(string);
                        i++;
                        map.put(string,i);
                    }
                }
                map.forEach((key, value) -> System.out.print(key + "(" + value + ")"));
            }else{
                System.out.println("请输入的字符串不符合要求,请重新输入");
            }


        }


    }
}
