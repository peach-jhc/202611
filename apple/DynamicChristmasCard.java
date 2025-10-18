import javax.swing.*;
import java.awt.*;
import java.util.Random;
import java.io.File;
import javax.imageio.ImageIO;
import java.io.IOException;

public class DynamicChristmasCard extends JPanel {
    private int treeHeight = 6;  // 树的层数
    private Random random = new Random();
    private boolean isLightsOn = true;  // 控制灯饰开关
    private Timer animationTimer;
    private Image customImage;  // 用来保存自定义图片
    private int snowX[] = new int[100];
    private int snowY[] = new int[100];
    private int snowSize[] = new int[100];

    public DynamicChristmasCard() {
        // 初始化画布大小
        setPreferredSize(new Dimension(2316 + 500, 3088 + 200));  // 图片尺寸和两颗圣诞树间距
        setBackground(Color.WHITE);  // 设置背景色

        // 尝试加载自定义照片（你可以修改路径以适应你的图片）
        try {
            customImage = ImageIO.read(new File("C:\\Users\\13296\\Java code\\basic-code3\\JHC\\apple\\照片\\2.png"));  // 替换成你自己的图片路径
        } catch (IOException e) {
            e.printStackTrace();
        }

        // 初始化雪花位置
        for (int i = 0; i < snowX.length; i++) {
            snowX[i] = random.nextInt(getWidth());
            snowY[i] = random.nextInt(getHeight());
            snowSize[i] = random.nextInt(3) + 2;  // 雪花大小
        }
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

        // 绘制左边的圣诞树
        drawTree(g, 50, 100);  // 左侧圣诞树的位置

        // 绘制右边的圣诞树
        drawTree(g, 450, 100);  // 右侧圣诞树的位置

        // 绘制祝福文字
        drawGreeting(g);

        // 中间插入自定义图片区域
        drawCustomPhotoArea(g);
    }

    private void drawSnow(Graphics g) {
        g.setColor(Color.WHITE);
        for (int i = 0; i < snowX.length; i++) {
            g.fillOval(snowX[i], snowY[i], snowSize[i], snowSize[i]);
            snowY[i] += 1 + random.nextInt(3);  // 雪花的下落速度
            if (snowY[i] > getHeight()) {
                snowY[i] = -5;  // 雪花重新从顶部开始
                snowX[i] = random.nextInt(getWidth());
            }
        }
    }

    private void drawTree(Graphics g, int xOffset, int yOffset) {
        g.setColor(new Color(186, 85, 211));  // 紫色树
        for (int i = 0; i < treeHeight; i++) {
            int width = 220 - (i * 35);
            g.fillPolygon(new int[]{xOffset + 220 - width / 2, xOffset + 220, xOffset + 220 + width / 2},
                    new int[]{yOffset + 120 + (i * 40), yOffset + 80 + (i * 40), yOffset + 120 + (i * 40)}, 3);
        }

        // 树干
        g.setColor(new Color(139, 69, 19));
        g.fillRect(xOffset + 170, yOffset + 400, 60, 60);

        // 绘制装饰品
        drawOrnaments(g, xOffset, yOffset);
    }

    private void drawOrnaments(Graphics g, int xOffset, int yOffset) {
        g.setColor(isLightsOn ? new Color(255, 192, 203) : new Color(173, 216, 230));  // 粉色和浅蓝色交替
        for (int i = 0; i < treeHeight; i++) {
            if (random.nextBoolean()) {
                g.fillOval(xOffset + 280 - (i * 15), yOffset + 100 + (i * 40), 15, 15);
                g.fillOval(xOffset + 320 + (i * 15), yOffset + 100 + (i * 40), 15, 15);
            }
        }
    }

    private void drawCustomPhotoArea(Graphics g) {
        // 绘制中间的自定义图片区域
        if (customImage != null) {
            // 动态调整图片位置和大小，确保它显示在中央
            int x = (getWidth() - customImage.getWidth(this)) / 2;
            int y = (getHeight() - customImage.getHeight(this)) / 2;
            g.drawImage(customImage, x, y, this);  // 绘制自定义图片
        }
    }

    private void drawGreeting(Graphics g) {
        // 绘制圣诞祝福文字
        g.setColor(Color.WHITE);
        g.setFont(new Font("Serif", Font.BOLD, 40));
        g.drawString("Merry Christmas!", 280, 50);
    }

    public void animateTree() {
        animationTimer = new Timer(500, e -> {
            isLightsOn = !isLightsOn;  // 切换灯饰
            repaint();
        });
        animationTimer.start();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("圣诞祝福");
        DynamicChristmasCard treePanel = new DynamicChristmasCard();
        frame.add(treePanel);

        // 设置为全屏模式
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);  // 最大化窗口
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setUndecorated(true);  // 去掉标题栏
        frame.setVisible(true);

        treePanel.animateTree();  // 启动动画
    }
}
