package UI;

import cn.hutool.core.io.FileUtil;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.nio.charset.Charset;
import java.util.ArrayList;

public class RegisterJFram extends JFrame implements ActionListener {
    JLabel usernameLabel = new JLabel("用户名:");
    JLabel passwordLabel = new JLabel("密码:");
    JLabel confirmPasswordLabel = new JLabel("确认密码:");

    JTextField usernameField = new JTextField();
    JPasswordField passwordField = new JPasswordField();
    JPasswordField confirmPasswordField = new JPasswordField();

    JButton registerButton = new JButton("注册");
    JButton backButton = new JButton("返回");

    public RegisterJFram() {
        this.setSize(400, 350);
        this.setTitle("注册");
        this.setLayout(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null); // 居中显示

        // 组件布局
        usernameLabel.setBounds(50, 50, 80, 30);
        usernameField.setBounds(140, 50, 200, 30);
        passwordLabel.setBounds(50, 100, 80, 30);
        passwordField.setBounds(140, 100, 200, 30);
        confirmPasswordLabel.setBounds(50, 150, 80, 30);
        confirmPasswordField.setBounds(140, 150, 200, 30);
        registerButton.setBounds(80, 220, 100, 40);
        backButton.setBounds(200, 220, 100, 40);

        // 添加组件
        this.add(usernameLabel);
        this.add(usernameField);
        this.add(passwordLabel);
        this.add(passwordField);
        this.add(confirmPasswordLabel);
        this.add(confirmPasswordField);
        this.add(registerButton);
        this.add(backButton);

        // 监听按钮
        registerButton.addActionListener(this);
        backButton.addActionListener(this);

        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == registerButton) {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());
            String confirmPassword = new String(confirmPasswordField.getPassword());

            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "用户名或密码不能为空！");
            } else if (!password.equals(confirmPassword)) {
                JOptionPane.showMessageDialog(this, "两次输入的密码不一致！");
            } else if (LoginJFram.map.containsKey(username)) {
                JOptionPane.showMessageDialog(this, "用户名已存在！");
            } else {
                // 注册成功

                JOptionPane.showMessageDialog(this, "注册成功！请登录");
                //添加在map集合,更新map
                LoginJFram.map.put(username, password);
                //把新的用户信息写入本地
                ArrayList<String> newuser=new ArrayList<>();
                newuser.add("user="+username+"&password="+password);
                FileUtil.appendLines(newuser,"C:\\Users\\13296\\Desktop\\123\\拼图小游戏用户信息.txt", Charset.forName("UTF-8"));
                this.setVisible(false);
                new LoginJFram();
            }
        } else if (e.getSource() == backButton) {
            this.setVisible(false);
            new LoginJFram();
        }
    }
}

