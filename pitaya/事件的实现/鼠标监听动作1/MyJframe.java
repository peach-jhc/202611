package 事件的实现.鼠标监听动作1;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class MyJframe extends JFrame implements MouseListener {
    Button button=new Button();
    public MyJframe(){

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
    button.setBounds(100,100,100,100);
    //给按钮绑定鼠标事件
        button.addMouseListener(this);
    //在隐藏容器添加鼠标
    this.getContentPane().add(button);

    //显示它
    this.setVisible(true);
}

    @Override
    public void mouseClicked(MouseEvent e) {
        System.out.println("单击 clicked");
    }

    @Override
    public void mousePressed(MouseEvent e) {
        System.out.println("按下不松 pressed.");
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        System.out.println("松开 released");
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        System.out.println("划入 entered");
    }

    @Override
    public void mouseExited(MouseEvent e) {
        System.out.println("划出 exited");
    }
}
