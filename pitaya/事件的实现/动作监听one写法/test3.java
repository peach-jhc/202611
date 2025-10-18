package 事件的实现.动作监听one写法;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class test3 {
    public static void main(String[] args) {
            //创建界面对象
            JFrame frame = new JFrame("Test");
            //设置界面宽高
            frame.setSize(600, 600);
            //设置界面标题
            frame.setTitle("吉航程在学习Java");
            //让他永久在上面
            frame.setAlwaysOnTop(true);
            //关闭方式
            frame.setDefaultCloseOperation(3);
            //取消默认居中,按XY轴排列
            frame.setLayout(null);


            //创建一个按钮对象
        JButton button=new JButton("点击");
        //设置按钮位置和按钮宽高
        button.setBounds(10, 10, 100, 100);
        //给按钮添加监听动作
        //button:组建对象,表示你要给那个组件添加事件
        //addActionlistener:表示我要给组件添加那个事件监听(动作监听 鼠标点击 空格)
        //参数就是触发按钮后 需要执行的代码
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("吉航程有大鸡巴");
            }
        });
        //把这个按钮添加在界面中 (不然看不见)
        frame.getContentPane().add(button);
        //frame.add(button);



            //运行这个窗口
            frame.setVisible(true);
    }
}
