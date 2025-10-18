package 集合练习题;

import java.util.ArrayList;

public class 添加字符且遍历 {
    public static void main(String[] args) {
        ArrayList<Character> list = new ArrayList<>();
        list.add('我');
        list.add('操');
        list.add('你');
        list.add('妈');
        list.add('逼');
        System.out.print("{");
        for (int i = 0; i < list.size(); i++) {
            if(i==list.size()-1){
                System.out.print(list.get(i));
            }else{
                System.out.print(list.get(i)+",");
            }

        }System.out.print("}");

    }
}
