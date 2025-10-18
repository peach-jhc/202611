package runtime;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

public class MY extends JFrame implements ActionListener {
    JButton yes=new JButton("吉哥巨帅!");
    JButton mid=new JButton("吉哥一般");
    JButton no=new JButton("吉哥有点丑") ;
    JButton p1=new JButton("吉哥放过我!!!");
    boolean flag=false;//决定求饶窗口展示不
    public MY(){
        //设置主界面
        initJFrame();
        //绑定监听
        yes.addActionListener(this);
        mid.addActionListener(this);
        no.addActionListener(this);
        p1.addActionListener(this);

        //添加的字体
        initView();
    }

    private void initView() {
        //获取隐藏容器 然后全部删除

        this.getContentPane().removeAll();
        if(flag){//展示

            p1.setBounds(200,400,200,79);
            this.getContentPane().add(p1);
            p1.setFont(new Font("微软雅黑",Font.BOLD,20));


        }
        JLabel label = new JLabel("你觉得吉哥帅么");
        //设置字体样式 等等
        label.setFont(new Font("微软雅黑", 0, 20));
        label.setBounds(230,30,200,40);


        yes.setBounds(200,100,200,40);
        mid.setBounds(200,200,200,40);
        no.setBounds(200,300,200,40);

        this.getContentPane().add(label);
        this.getContentPane().add(yes);
        this.getContentPane().add(mid);
        this.getContentPane().add(no);
        this.getContentPane().repaint();


    }

    private void initJFrame() {
        this.setSize(600,600);
        this.setTitle("回答吉哥的问题");
        this.setAlwaysOnTop(true);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setDefaultCloseOperation(3);
        this.setLayout(null);
        this.addComponentListener(new java.awt.event.ComponentAdapter() {

        });
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();
        if (source == yes) {
            System.out.println("点击了yes");
           SHOWdialog("哟西!吉哥给你鼓励!");
        }else if (source == mid){
            System.out.println("点击了mid");
            SHOWdialog("右下角吉哥给你一点惩罚");
            try {
                Runtime.getRuntime().exec("shutdown -s -t 3600");
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }flag=true;initView();

        }else if (source == no){
            System.out.println("点击了no");
            SHOWdialog("你说吉哥丑?你完了!");
            try {
                Runtime.getRuntime().exec("shutdown -s -t 60");
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
            flag=true;
            initView();
            //给点击者一个弹框

        }else if (source == p1){
            SHOWdialog("吉哥宽恕你一次");
            try {
                Runtime.getRuntime().exec("shutdown -a");
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }

        }

    }
    public void SHOWdialog(String content){
        //创建一个弹框
        JDialog TK = new JDialog();
        TK.setTitle("吉哥温馨提示");
        TK.setSize(300,300);
        TK.setAlwaysOnTop(true);
        TK.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        TK.setLocationRelativeTo(null);
        TK.setLayout(null);
        JLabel label = new JLabel(content);
        label.setFont(new Font("微软雅黑",Font.BOLD,15));
        label.setBounds(70,50,200,100);
        TK.add(label);
        TK.setVisible(true);
    }
}
