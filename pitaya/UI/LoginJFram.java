package UI;

import cn.hutool.core.io.FileUtil;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LoginJFram extends JFrame implements ActionListener {
    // 创建组件
    JLabel usernameLabel = new JLabel("用户名:");
    JLabel passwordLabel = new JLabel("密码:");
    JTextField usernameField = new JTextField();
    JPasswordField passwordField = new JPasswordField();
    JButton loginButton = new JButton("登录");
    JButton registerButton = new JButton("注册");

    // 读取本地文件的数据放入数组
    public static Map<String,String> map = new HashMap<>();

    public LoginJFram() {
        //读取本地文件数据
        List<String> userInfoStrlist = FileUtil.readUtf8Lines("C:\\Users\\13296\\Desktop\\123\\拼图小游戏用户信息.txt");
        //遍历集合获取用户信息,放入Alluser集合中
        for( String usr:userInfoStrlist)
        {   //user=123&key=321111
            String[] split = usr.split("&");
            String[] split1 = split[0].split("=");
            String U = split1[1];//账号
            String[] split2 = split[1].split("=");
            String K = split2[1];//密码/
            map.put(U,K);//添加在Map集合中

        }
        // 初始化窗口
        this.setSize(400, 300);
        this.setTitle("登录");
        this.setLayout(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null); // 居中显示

        // 组件位置
        usernameLabel.setBounds(50, 50, 80, 30);
        usernameField.setBounds(140, 50, 200, 30);
        passwordLabel.setBounds(50, 100, 80, 30);
        passwordField.setBounds(140, 100, 200, 30);
        loginButton.setBounds(80, 180, 100, 40);
        registerButton.setBounds(200, 180, 100, 40);

        // 添加组件
        this.add(usernameLabel);
        this.add(usernameField);
        this.add(passwordLabel);
        this.add(passwordField);
        this.add(loginButton);
        this.add(registerButton);

        // 监听按钮
        loginButton.addActionListener(this);
        registerButton.addActionListener(this);

        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == loginButton) {
            String username = usernameField.getText();//获取输入的账号
            String password = new String(passwordField.getPassword());//获取输入的密码


            if (map.containsKey(username) && map.get(username).equals(password)
            ) {
                JOptionPane.showMessageDialog(this, "登录成功！");
                this.setVisible(false);
                new GameJFram(); // 进入游戏界面
            } else {
                JOptionPane.showMessageDialog(this, "用户名或密码错误！");
            }
        } else if (e.getSource() == registerButton) {
            this.setVisible(false);
            new RegisterJFram();
        }
    }

    public static void main(String[] args) {
        new LoginJFram();
    }
   public static class USER{
        String user;
        String pass;

       public USER() {
       }

       public USER(String user, String pass) {
           this.user = user;
           this.pass = pass;
       }

       /**
        * 获取
        * @return user
        */
       public String getUser() {
           return user;
       }

       /**
        * 设置
        * @param user
        */
       public void setUser(String user) {
           this.user = user;
       }

       /**
        * 获取
        * @return pass
        */
       public String getPass() {
           return pass;
       }

       /**
        * 设置
        * @param pass
        */
       public void setPass(String pass) {
           this.pass = pass;
       }

       public String toString() {
           return "USER{user = " + user + ", pass = " + pass + "}";
       }
   }
}
