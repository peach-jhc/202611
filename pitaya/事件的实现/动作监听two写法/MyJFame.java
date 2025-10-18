package 事件的实现.动作监听two写法;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MyJFame extends JFrame implements ActionListener {
    Button button=new Button("botton");
    Button button1=new Button("botton1");
    public MyJFame(){ //创建界面对象

        //设置界面宽高
        this.setSize(1000, 680);
        //设置界面标题
        this.setTitle("吉航程在学习Java");
        //让他永久在上面
        this.setAlwaysOnTop(true);
        //关闭方式
        this.setDefaultCloseOperation(3);
        //取消默认居中,按XY轴排列
        this.setLayout(null);
        button.setBounds(60,60,100,100);
        button.addActionListener(this);
        button1.setBounds(100,100,200,200);
        button1.addActionListener(this);
        this.add(button);
        this.add(button1);

       this.setVisible(true);
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();
        if(source==button){
            System.out.println("卧槽尼玛");
        }else if(source==button1){
            System.out.println("我玩鸡巴");
        }
    }
}
