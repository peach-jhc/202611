package 德州扑克;

import java.util.*;

public class PokerGame2 {
    //第二种价值排序

    static ArrayList<String> list = new ArrayList<>();
    static HashMap<String, Integer> map = new HashMap<>();

    //牌盒
    static {
        //准备牌
        //♠️♥️♣️♦️
        //"3,4,5,6,7,8,9,10,J,Q,K,A,2"
        String[] color = {"♠", "♥", "♣", "♦"};
        String[] number = {"3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K", "A", "2"};

        //给牌盒添加牌
        for (String c : color) {
            for (String n : number) {
                list.add(c + n);
            }
        }
        list.add(" 小王");
        list.add(" 大王");

        //指定牌的价值
        map.put("J", 11);
        map.put("Q", 12);
        map.put("K", 13);
        map.put("A", 14);
        map.put("2", 15);
        map.put("小王", 16);
        map.put("大王", 17);

    }

    public PokerGame2() {
        Collections.shuffle(list);//洗牌
        //发牌
        ArrayList<String> lord = new ArrayList<>();
        ArrayList<String> Poker1 = new ArrayList<>();
        ArrayList<String> Poker2 = new ArrayList<>();
        ArrayList<String> Poker3 = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            String poke = list.get(i);
            if (i <= 2) {
                lord.add(poke);
                continue;
            } else if (i % 3 == 0) {
                Poker1.add(poke);
            } else if (i % 3 == 1) {
                Poker2.add(poke);
            } else if (i % 3 == 2) {
                Poker3.add(poke);
            }
        }
        //排序
        order(lord);
        order(Poker1);
        order(Poker2);
        order(Poker3);
        //看牌
        lookPoker("底牌",lord);
        lookPoker("吉航程",Poker1);
        lookPoker("冯国梅",Poker2);
        lookPoker("吉妮妮",Poker3);

    }
    public void lookPoker(String name,ArrayList<String> list){
        //参数1 玩家名字 参数2玩家牌
        System.out.print(name+": ");
        for(String poker:list){
            System.out.print(poker+",");
        }
        System.out.println();

    }

    //利用牌的价值排序
    public void order(ArrayList<String> list) {
        Collections.sort(list, new Comparator<String>() {
            //二分查找+插入排序 Arrays.sort
            @Override
            public int compare(String o1, String o2) {
                //o1表示要插入的牌 o2表示已经再序列中的牌
                //o1-o2 负数o1小 排前面
                //o1-o2 正数o1大 排后面
                //o1-o2 0 一样大 按花色再排

                //1.计算的o1花色和价值
                String color1 = o1.substring(0, 1);//o1花色
                int Value1 = getValue(o1);//o1价值
                //2.计算的o2花色和价值
                String color2 = o1.substring(0, 1);//o2花色
                int Value2 = getValue(o2);//o2价值
                //3.比较他们的价值
                int i = Value1 - Value2;


                return i == 0 ? color1.compareTo(color2) : i;
            }
        });
    }

    //计算牌的价值
    //参数:牌
    //返回值:价值
    public int getValue(String poker) {
        //截取牌上的数字
        String number = poker.substring(1);
        //拿着这个数字去map集合判断是否存在
        //存在获取价值,不存在本身就是价值(类型转换)
        if (map.containsKey(number)) {
            return map.get(number);
        } else {
            return Integer.parseInt(number);
        }
    }

    public static void main(String[] args) {
        new PokerGame2();
    }
}
