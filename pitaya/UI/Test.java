package UI;

import javax.swing.*;

public class Test {
    public static void main(String[] args) {
        //1.创建一个游戏的主界面
        JFrame gameJframe = new JFrame();//这个就是图片的javabean
        gameJframe.setSize(603,680);//默认隐藏的
        gameJframe.setVisible(true);//里面是true展示界面
        //2.创建一个登录界面
        JFrame looginJframe = new JFrame();
        looginJframe.setSize(488,430);
        looginJframe.setVisible(true);
        //3.创建一个注册界面
        JFrame registerJframe = new JFrame();
        registerJframe.setSize(488,500);
        registerJframe.setVisible(true);
        //4.



    }
}
