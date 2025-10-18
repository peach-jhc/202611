package fgm;

import javax.swing.*;  // 用于GUI组件
import java.awt.*;  // 用于布局和颜色
import java.awt.event.ActionEvent;  // 用于处理按钮事件
import java.awt.event.ActionListener;  // 用于按钮监听
import javax.sound.sampled.*;  // 用于播放音频
import java.io.File;  // 用于加载音频文件
import java.io.IOException;  // 处理IO异常

public class LoveInterface extends JFrame implements ActionListener {
    // 窗口大小设置
    private static final int WINDOW_WIDTH = 814;
    private static final int WINDOW_HEIGHT = 820;

    // 定义按钮
    private JButton button1;
    private JButton button2;
    private JButton button3;

    public LoveInterface() {
        // 设置窗口标题
        super("Love Story Jhc and Fgm orNN ");

        // 设置窗口大小和居中
        setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);  // 绝对布局

        // 添加背景图片
        ImageIcon backgroundImage = new ImageIcon("C:\\Users\\13296\\Java code\\basic-code3\\JHC\\pitaya\\美女\\img_6.png");
        JLabel background = new JLabel(backgroundImage);
        background.setBounds(0, 0, WINDOW_WIDTH, WINDOW_HEIGHT);
        setContentPane(background);  // 将背景图片设为内容面板

        // 添加按钮1: 第一次见面的照片
        button1 = new JButton("第一次聊天");
        button1.setBounds(40, 600, 200, 50);
        button1.setBackground(Color.CYAN);
        button1.setOpaque(true);
        button1.setBorderPainted(false);
        button1.addActionListener(this);  // 将监听器添加到按钮
        add(button1);

        // 添加按钮2: 第一次见面的照片
        button2 = new JButton("第一次见面");
        button2.setBounds(290, 600, 200, 50);
        button2.setBackground(Color.pink);
        button2.setOpaque(true);
        button2.setBorderPainted(false);
        button2.addActionListener(this);
        add(button2);

        // 添加按钮3: 第一次养猫的照片
        button3 = new JButton("第一次养猫");
        button3.setBounds(540, 600, 200, 50);
        button3.setBackground(Color.ORANGE);
        button3.setOpaque(true);
        button3.setBorderPainted(false);
        button3.addActionListener(this);
        add(button3);

        // 添加名字和爱心
        JLabel nameLabel = new JLabel("吉航程 ❤冯国梅  ", SwingConstants.CENTER);
        nameLabel.setFont(new Font("SansSerif", Font.BOLD, 40));
        nameLabel.setForeground(Color.white);
        nameLabel.setBounds(0, 50, WINDOW_WIDTH, 50);  // 顶部居中显示
        add(nameLabel);

        // 播放背景音乐
        playBackgroundMusic("C:\\Users\\13296\\Desktop\\38e8c51d29572caf06d64081e3ff98a4.wav");

        setVisible(true);  // 显示窗口
    }

    // 实现 ActionListener 接口的 actionPerformed 方法
    @Override
    public void actionPerformed(ActionEvent e) {
        // 判断是哪个按钮被点击，并显示相应的图片
        if (e.getSource() == button1) {
            showPhoto("C:\\Users\\13296\\Java code\\basic-code3\\JHC\\pitaya\\美女\\img_3.png", "第一次聊天");
        } else if (e.getSource() == button2) {
            showPhoto("C:\\Users\\13296\\Java code\\basic-code3\\JHC\\pitaya\\美女\\img_1.png", "第一次见面");
        } else if (e.getSource() == button3) {
            showPhoto("C:\\Users\\13296\\Java code\\basic-code3\\JHC\\pitaya\\美女\\img_2.png", "第一次养猫");
        }
    }

    // 显示弹窗的方法
    private void showPhoto(String imagePath, String title) {
        JDialog dialog = new JDialog(this, title, true);
        dialog.setSize(660, 668);
        dialog.setLocationRelativeTo(this);  // 弹窗居中
        JLabel photoLabel = new JLabel(new ImageIcon(imagePath));
        dialog.add(photoLabel);
        dialog.setVisible(true);
    }

    // 播放背景音乐
    public static void playBackgroundMusic(String filePath) {
        try {
            File musicFile = new File(filePath);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(musicFile);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.loop(Clip.LOOP_CONTINUOUSLY);
            clip.start();
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        // 启动界面
        new LoveInterface();
    }
}
