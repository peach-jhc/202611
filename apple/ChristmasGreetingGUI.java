import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;
import java.awt.image.BufferedImage;

public class ChristmasGreetingGUI {
    public static void main(String[] args) {
        // 创建 JFrame 窗口
        JFrame frame = new JFrame("圣诞祝福");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 900);  // 设置窗口大小
        frame.setLocationRelativeTo(null);  // 窗口居中

        // 创建一个面板
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // 设置渐变背景
                GradientPaint gradient = new GradientPaint(0, 0, new Color(255, 255, 255), 0, getHeight(), new Color(204, 204, 255));
                ((Graphics2D) g).setPaint(gradient);
                g.fillRect(0, 0, getWidth(), getHeight());

                // 绘制圣诞树和照片
                drawChristmasTrees(g);
                drawImage(g);
            }
        };

        // 设置面板的布局
        panel.setLayout(null);

        // 在面板上添加文本框，供输入祝福语
        JTextArea textArea = new JTextArea("在这里输入祝福语...");
        textArea.setBounds(100, 50, 600, 100);  // 文字输入框位置
        textArea.setFont(new Font("Serif", Font.BOLD, 20));
        textArea.setForeground(new Color(0, 102, 204));  // 蓝色字体
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setBackground(new Color(255, 255, 204));  // 浅黄色背景
        panel.add(textArea);

        // 添加面板到框架
        frame.add(panel);
        frame.setVisible(true);
    }

    // 绘制圣诞树
    private static void drawChristmasTrees(Graphics g) {
        // 左侧圣诞树
        g.setColor(new Color(34, 139, 34));  // 绿色
        g.fillPolygon(new int[]{100, 50, 150}, new int[]{150, 300, 300}, 3);  // 顶部三角形
        g.fillPolygon(new int[]{100, 30, 170}, new int[]{230, 400, 400}, 3);  // 中部三角形
        g.fillPolygon(new int[]{100, 10, 190}, new int[]{310, 500, 500}, 3);  // 底部三角形

        // 圣诞树装饰：小球
        g.setColor(Color.RED);
        g.fillOval(85, 200, 10, 10);
        g.fillOval(120, 250, 10, 10);
        g.fillOval(110, 300, 10, 10);

        // 星星
        g.setColor(Color.YELLOW);  // 黄色用于星星
        g.fillOval(95, 125, 10, 10);  // 圣诞树顶星星

        // 右侧圣诞树
        g.setColor(new Color(34, 139, 34));  // 绿色
        g.fillPolygon(new int[]{600, 550, 650}, new int[]{150, 300, 300}, 3);  // 顶部三角形
        g.fillPolygon(new int[]{600, 530, 670}, new int[]{230, 400, 400}, 3);  // 中部三角形
        g.fillPolygon(new int[]{600, 510, 690}, new int[]{310, 500, 500}, 3);  // 底部三角形

        // 圣诞树装饰：小球
        g.setColor(Color.RED);
        g.fillOval(590, 200, 10, 10);
        g.fillOval(620, 250, 10, 10);
        g.fillOval(630, 300, 10, 10);

        // 星星
        g.setColor(Color.YELLOW);  // 黄色用于星星
        g.fillOval(595, 125, 10, 10);  // 圣诞树顶星星
    }

    // 绘制居中的照片
    private static void drawImage(Graphics g) {
        try {
            // 加载自定义照片
            BufferedImage img = ImageIO.read(new File("your-photo.jpg"));  // 替换为你的照片路径
            int x = (800 - img.getWidth()) / 2;  // 照片水平居中
            int y = 150;  // 照片的Y坐标
            g.drawImage(img, x, y, null);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
