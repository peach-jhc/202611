import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SimpleChristmasTree extends JPanel {

    private int snowY = 0;  // 雪花的初始 Y 坐标
    private int snowSpeed = 2;  // 雪花的下落速度

    public SimpleChristmasTree() {
        Timer timer = new Timer(30, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                snowY += snowSpeed;
                if (snowY > getHeight()) {
                    snowY = 0;  // 如果雪花掉出屏幕，重新从顶部开始
                }
                repaint();  // 每次更新都重新绘制
            }
        });
        timer.start();  // 启动定时器
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // 设置背景颜色
        setBackground(Color.RED);

        // 绘制圣诞树
        drawTree(g);

        // 绘制雪花
        drawSnow(g);

        // 绘制礼物
        drawGifts(g);
    }

    // 绘制圣诞树
    private void drawTree(Graphics g) {
        g.setColor(Color.GREEN);

        // 绘制三角形的圣诞树
        g.fillPolygon(new int[]{300, 250, 350}, new int[]{100, 300, 300}, 3); // 第一层
        g.fillPolygon(new int[]{300, 230, 370}, new int[]{150, 250, 250}, 3); // 第二层
        g.fillPolygon(new int[]{300, 210, 390}, new int[]{200, 200, 200}, 3); // 第三层

        // 绘制树干
        g.setColor(new Color(139, 69, 19));  // 树干的颜色
        g.fillRect(270, 300, 60, 80);
    }

    // 绘制雪花
    private void drawSnow(Graphics g) {
        g.setColor(Color.WHITE);
        g.fillOval(300, snowY, 10, 10);  // 雪花位置
    }

    // 绘制礼物
    private void drawGifts(Graphics g) {
        g.setColor(Color.RED);
        g.fillRect(250, 400, 50, 50);  // 礼物1
        g.setColor(Color.GREEN);
        g.fillRect(300, 400, 50, 50);  // 礼物2
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Simple Christmas Tree");
        SimpleChristmasTree treePanel = new SimpleChristmasTree();

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 600);
        frame.add(treePanel);
        frame.setVisible(true);
    }
}
