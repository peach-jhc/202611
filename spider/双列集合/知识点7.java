package 双列集合;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

public class 知识点7 {
    public static void main(String[] args) {
        //100个人,冬游,ABCD四个景点,
        //每个学生只能去一个景点,请统计哪个景点想去的人数最多
        //景点是键 票数是值 覆盖值

        //1.需要同学们先投票的
        String[]arr={"九寨沟","稻城","香港","美国"};
        //2.利用随机数,投票100次,然后记录在集合里
        ArrayList<String> list=new ArrayList<>();
        Random r=new Random();
        for (int i = 0; i < 100; i++) {
            int index = r.nextInt(arr.length);
            list.add(arr[index]);
        }
        //3.统计,有时候统计的东西比较多 不方便使用计数器思想
        //我们可利用Map集合的覆盖性来统计
        HashMap<String,Integer> map=new HashMap<>();
        for(String name:list){
            //判断当前景点在map中是否存在
            if(!map.containsKey(name)){
                //键若不存在,添加进去
                map.put(name,1);
            }else{//键若存在,先获取原本投票次数
                Integer i = map.get(name);
                i++;
                map.put(name,i);
            }
        }
        System.out.println(map);
    }
}
