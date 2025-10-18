package 德州扑克;

import java.util.*;

public class PokerGame1 {
    //利用序号排序 只需要牌和序号产生对应关系 不需要排序
    static HashMap<Integer, String> map = new HashMap<Integer, String>();
    static ArrayList<Integer> list = new ArrayList<>();

    static {
        //准备牌
        //♠️♥️♣️♦️
        //"3,4,5,6,7,8,9,10,J,Q,K,A,2"
        String[] color = {"♠", "♥", "♣", "♦"};
        String[] number = {"3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K", "A", "2"};

        int serialNumber = 1;
        for (String n : number) {
            for (String c : color) {
                map.put(serialNumber, c + n);
                list.add(serialNumber);
                serialNumber++;

            }
        }
        map.put(serialNumber, "小王");
        list.add(serialNumber);
        serialNumber++;
        map.put(serialNumber, "大王");
        list.add(serialNumber);

    }



    public PokerGame1() {
        //洗牌
        Collections.shuffle(list);
        //发牌
        TreeSet<Integer> lord = new TreeSet<>();
        TreeSet<Integer> Poker1 = new TreeSet<>();
        TreeSet<Integer> Poker2 = new TreeSet<>();
        TreeSet<Integer> Poker3 = new TreeSet<>();


        for (int i = 0; i < list.size(); i++) {
            int serialNumber = list.get(i);
            if (i<=2){
                lord.add(serialNumber);
                continue;
            }
            if (i %3==0){Poker1.add(serialNumber);}
            if (i %3==1){Poker2.add(serialNumber);}
            if (i %3==2){Poker3.add(serialNumber);}
        }
        //看牌
        lookPoker("底牌",lord);
        lookPoker("吉航程",Poker1);
        lookPoker("冯国梅",Poker2);
        lookPoker("吉妮妮",Poker3);

        }

    public static void main(String[] args) {
        new PokerGame1();
    }
    public void lookPoker(String name,TreeSet<Integer> tes)
    {
        //参数1 玩家的名字
        //参数2 牌的序号
        //遍历TreeSet集合得到每一个序号,拿着序号再找牌
        System.out.println(name+";");
        for (int serialNumber : tes) {
            System.out.print(map.get(serialNumber));
        }
        System.out.println();


    }
    }





