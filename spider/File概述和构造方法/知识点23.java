package File概述和构造方法;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class 知识点23 {
    public static void main(String[] args) {
        //统计一个文件夹里面各种文件有好多
        Map<String, Integer> map = getCount(new File("C:\\Users"));
        System.out.println(map);

    }
    public static Map<String, Integer> getCount(File file){
        Map<String, Integer> map = new HashMap<String, Integer>();
        File[] files = file.listFiles();
        if (files != null) {
            for(File f : files){
                if(f.isFile()){
                    //是文件 统计
                    String name = f.getName();
                    String[] split = name.split("\\.");
                    if(split.length >= 2){
                        String endname=split[split.length-1];
                        if(map.containsKey(endname)){
                            //存在
                            int i = map.get(endname);
                            map.put(endname, i+1);
                        }else{
                            //不存在
                            map.put(endname,1);
                        }
                    }

                }else{
                    //文件夹 递归
                    Map<String, Integer> Sonmap = getCount(f);
                    Set<Map.Entry<String, Integer>> entries = Sonmap.entrySet();
                    for(Map.Entry<String, Integer> entry : entries){
                        if(map.containsKey(entry.getKey())){
                            //存在
                           int value = entry.getValue();
                           map.put(entry.getKey(), value+map.get(entry.getKey()));
                        }else{
                            //不存在
                            map.put(entry.getKey(),entry.getValue());
                        }
                    }

                }
            }

        }return map;
    }
}
