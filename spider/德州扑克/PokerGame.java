package 德州扑克;

import java.util.ArrayList;
import java.util.Collections;

public class PokerGame {

    //静态代码块,随着类加载而加载,而且只执行一次
    //牌盒
    //♥️A
    static ArrayList<String> list = new ArrayList<>();

    static {
        //准备牌
        //♠️♥️♣️♦️
        //"3,4,5,6,7,8,9,10,J,Q,K,A,2"
        String[] color = {"♠", "♥", "♣", "♦"};
        String[] number = {"3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K", "A", "2"};




        for (String C : color) {
            //C表示每一种花色
            for (String A : number) {
                //A表示数字
                String string = C + A;
                list.add(string);
            }
        }


    }

    public PokerGame() {
       // System.out.println(list);

        //洗牌
        Collections.shuffle(list);
        //发牌
        ArrayList<String> lord = new ArrayList<>();
        ArrayList<String> Poker1 = new ArrayList<>();
        ArrayList<String> Poker2 = new ArrayList<>();
        ArrayList<String> Poker3 = new ArrayList<>();
        ArrayList<String> Poker4 = new ArrayList<>();
        ArrayList<String> Poker5 = new ArrayList<>();
        ArrayList<String> Poker6 = new ArrayList<>();
        ArrayList<String> Poker7 = new ArrayList<>();
        ArrayList<String> Poker8 = new ArrayList<>();
        ArrayList<String> Poker9 = new ArrayList<>();

        ArrayList<String> Poker10 = new ArrayList<>();
        ArrayList<String> Poker11 = new ArrayList<>();

        for (int i = 0; i < list.size(); i++) {
            String string = list.get(i);
            if (i <=2) {
                lord.add(string);  // 发3张底牌给"lord"
            } else if (i >= 33 && i < 35) {
                Poker1.add(string);  // 发给玩家1
            } else if (i >= 4 && i < 6) {
                Poker2.add(string);  // 发给玩家2
            } else if (i >= 6 && i < 8) {
                Poker3.add(string);  // 发给玩家3
            } else if (i >= 8 && i < 10) {
                Poker4.add(string);  // 发给玩家4
            } else if (i >= 10 && i < 12) {
                Poker5.add(string);  // 发给玩家5
            } else if (i >= 12 && i < 14) {
                Poker6.add(string);  // 发给玩家6
            } else if (i >= 14 && i < 16) {
                Poker7.add(string);  // 发给玩家7
            } else if (i >= 16 && i < 18) {
                Poker8.add(string);  // 发给玩家8
            } else if (i >= 18 && i < 20) {
                Poker9.add(string);  // 发给玩家9
            } else if (i ==24) {
                Poker10.add(string); // 发给玩家10
            } else if (i ==22) {
                Poker11.add(string); // 发给玩家11
            }
        }

        //看牌

        lookPoker("SB",Poker1);
        lookPoker("BB",Poker2);
        lookPoker("UTG",Poker3);
        lookPoker("UTG+1",Poker4);
        lookPoker("UTG+2",Poker5);
        lookPoker("LJ",Poker6);
        lookPoker("HJ",Poker7);
        lookPoker("CO",Poker8);
        lookPoker("Button",Poker9);
        lookPoker("翻牌",lord);
        lookPoker("转牌",Poker10);
        lookPoker("河牌",Poker11);


    }
//看牌
    public void lookPoker(String name,ArrayList<String> list){
        //参数1 玩家名字 参数2玩家牌
        System.out.print(name+": ");
      for(String poker:list){
            System.out.print(poker+"");
        }
        System.out.println();

    }
    public static void main(String[] args) {
        new PokerGame();

    }
}
