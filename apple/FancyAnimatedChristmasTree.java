import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class FancyAnimatedChristmasTree extends JPanel {
    private int treeHeight = 6;  // 树的层数
    private Random random = new Random();
    private boolean isLightsOn = true;  // 控制灯饰开关
    private Timer animationTimer;

    public FancyAnimatedChristmasTree() {
        setPreferredSize(new Dimension(600, 600));  // 设置画布大小
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // 绘制背景渐变色
        Graphics2D g2d = (Graphics2D) g;
        GradientPaint gradient = new GradientPaint(0, 0, new Color(135, 206, 250), 0, getHeight(), new Color(255, 182, 193));
        g2d.setPaint(gradient);
        g2d.fillRect(0, 0, getWidth(), getHeight());

        // 绘制雪花
        drawSnow(g);

        // 绘制圣诞树
        drawTree(g);

        // 绘制灯饰
        drawOrnaments(g);

        // 绘制星星和光晕
        drawStar(g);

        // 绘制礼物
        drawGifts(g);
    }

    private void drawSnow(Graphics g) {
        g.setColor(Color.WHITE);
        for (int i = 0; i < 100; i++) {
            int x = random.nextInt(getWidth());
            int y = random.nextInt(getHeight());
            int size = random.nextInt(3) + 2;  // 雪花大小随机
            g.fillOval(x, y, size, size);
        }
    }

    private void drawTree(Graphics g) {
        g.setColor(new Color(186, 85, 211));  // 紫色树
        for (int i = 0; i < treeHeight; i++) {
            int width = 220 - (i * 35);
            g.fillPolygon(new int[]{300 - width / 2, 300, 300 + width / 2},
                    new int[]{120 + (i * 40), 80 + (i * 40), 120 + (i * 40)}, 3);
        }

        // 树干
        g.setColor(new Color(139, 69, 19));
        g.fillRect(270, 400, 60, 60);
    }

    private void drawOrnaments(Graphics g) {
        g.setColor(isLightsOn ? new Color(255, 192, 203) : new Color(173, 216, 230));  // 粉色和浅蓝色交替
        for (int i = 0; i < treeHeight; i++) {
            if (random.nextBoolean()) {
                g.fillOval(280 - (i * 15), 100 + (i * 40), 15, 15);
                g.fillOval(320 + (i * 15), 100 + (i * 40), 15, 15);
            }
        }
    }

    private void drawStar(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(new Color(255, 223, 0));
        g2d.fillPolygon(new int[]{290, 300, 310}, new int[]{70, 40, 70}, 3);

        // 绘制星星光晕
        g2d.setColor(new Color(255, 223, 0, 128));
        g2d.fillOval(275, 25, 50, 50);
    }

    private void drawGifts(Graphics g) {
        g.setColor(new Color(255, 105, 180));  // 粉色礼物
        g.fillRect(180, 460, 60, 60);
        g.setColor(new Color(135, 206, 250));  // 浅蓝礼物
        g.fillRect(360, 460, 60, 60);

        // 添加礼物装饰
        g.setColor(Color.WHITE);
        g.drawLine(210, 460, 210, 520);  // 粉色礼物丝带
        g.drawLine(180, 490, 240, 490);

        g.drawLine(390, 460, 390, 520);  // 蓝色礼物丝带
        g.drawLine(360, 490, 420, 490);
    }

    public void animateTree() {
        animationTimer = new Timer(500, e -> {
            isLightsOn = !isLightsOn;  // 切换灯饰
            repaint();
        });
        animationTimer.start();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("梦幻圣诞树");
        FancyAnimatedChristmasTree treePanel = new FancyAnimatedChristmasTree();
        frame.add(treePanel);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);  // 将窗口居中显示

        treePanel.animateTree();  // 启动动画
    }
}