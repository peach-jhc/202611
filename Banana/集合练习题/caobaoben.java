package 集合练习题;

import java.util.ArrayList;
import java.util.Random;

public class caobaoben {
    public static void main(String[] args) {
        getcode();
    }
    public static String getcode(){
        //创建一个集合 添加所有大小写字母
        ArrayList<Character>list=new ArrayList<>();
        for (int i = 0; i < 26; i++) {
            list.add((char)('a'+i));
            list.add((char)('A'+i));
        }
        Random r=new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 4; i++) {
            int index = r.nextInt(list.size());
            Character c = list.get(index);
            sb.append(c);
        }
        int anInt = r.nextInt(10);
        char[] charArray = sb.append(anInt).toString().toCharArray();
        for (int i = 0; i < charArray.length; i++) {
            int anInt1 = r.nextInt(charArray.length);
            char x
                    =charArray[i
                    ];
            charArray[i
                    ] = charArray[anInt1];
            charArray[anInt1] = x;
        }String yzm=new String(charArray);
        return  yzm;
    }
}
