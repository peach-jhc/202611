package 事件的实现.键盘监听;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class JF extends JFrame implements KeyListener{
    Button a=new Button();
    Button b=new Button();
    public JF(){
        this.setSize(600,900);
        this.setTitle("格温带蓝buff");
        this.setAlwaysOnTop(true);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(null);
        //给整个窗口键盘监听
        //好理解 前this是本类创建的对象窗口
        //addKeyListener是给这个对象窗口都键盘监听
        //后this是重写的KeyListener抽象类的方法 就是下面那一坨@
        this.addKeyListener(this);
        this.setVisible(true);


    }

    @Override
    public void keyTyped(KeyEvent e) {
        System.out.println( );
    }

    @Override
    public void keyPressed(KeyEvent e) {
        System.out.println("按下键盘不松");
    }
    //如果按下没送开 他要一直运行 就是重复调用KeyPressed方法
    @Override
    public void keyReleased(KeyEvent e) {
        System.out.println("按下键盘松开");
        //获取键盘上每一个按键的编号
        int keyCode = e.getKeyCode();
        System.out.println(keyCode);
        //每个都是唯一编号
        if(keyCode == 65){
            System.out.println("你按的是A");
        }else {
            System.out.println("你按的不是A");
        }

    }
}
