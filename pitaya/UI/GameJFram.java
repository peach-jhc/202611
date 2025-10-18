package UI;

import javax.sound.sampled.*;
import javax.swing.*;
import javax.swing.border.BevelBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.*;
import java.util.Properties;
import java.util.Random;


public class GameJFram extends JFrame implements KeyListener, ActionListener {
    //JFram是界面 ,他的子类也是界面
    //规定:GameJFram这个界面表示游戏主界面
    //以后跟游戏相关的逻辑写在这个类中
    //创建二维数组了:用来管理数据 加载图片的时候根据二维数组的数据开始加载

    //创建选项下面的条目对象
    JMenuItem replayItem = new JMenuItem("重新游戏");
    JMenuItem reLoginItem = new JMenuItem("重新登录");
    JMenuItem closeItem = new JMenuItem("关闭游戏");

    JMenuItem accounItem = new JMenuItem("公众号");
    JMenuItem beautifulGirl = new JMenuItem("美女");
    JMenuItem jinx = new JMenuItem("金克丝");
    JMenuItem handsomeBoy = new JMenuItem("美腿");

    JMenu saveJMenu = new JMenu("存档");
    JMenu loadJMenu = new JMenu("读档");

    JMenuItem saveJMenu0 = new JMenuItem("存档0(空)");
    JMenuItem saveJMenu1 = new JMenuItem("存档1(空)");
    JMenuItem saveJMenu2 = new JMenuItem("存档2(空)");
    JMenuItem saveJMenu3 = new JMenuItem("存档3(空)");
    JMenuItem saveJMenu4 = new JMenuItem("存档4(空)");

    JMenuItem loadJMenu0 = new JMenuItem("读档0(空)");
    JMenuItem loadJMenu1 = new JMenuItem("读档1(空)");
    JMenuItem loadJMenu2 = new JMenuItem("读档2(空)");
    JMenuItem loadJMenu3 = new JMenuItem("读档3(空)");
    JMenuItem loadJMenu4 = new JMenuItem("读档4(空)");


    //统计步数
    int step = 0;
    int[][] data = new int[4]
            [4];
    //记录空白方块在二维数组中的位置
    int x = 0;
    int y = 0;
    //定义一个字符串 展示图片储存位置
    String path = "C:\\Users\\13296\\Java code\\basic-code3\\JHC\\pitaya\\美女\\";
    String fileExtension = ".jpg";
    int[][] win = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12},
            {13, 14, 15, x}};

    public GameJFram() {
        //初始化界面
        initJFrame();
        //初始化菜单
        initJMenuBar();
        //初始化数据(打乱图片)
        initData();
        //初始化图片(根据打乱之后的结果去加载图片)
        initImage();
        this.setVisible(true);//显示这个窗口,写在最后 因为前面很多初始化
    }

    private void initData() {
        int[] arr = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15};
        //打乱数组
        Random rand = new Random();
        for (int i = 0; i < arr.length; i++) {
            int x = rand.nextInt(arr.length);
            int y = arr[i];
            arr[i] = arr[x];
            arr[x] = y;
        }
        //给二维数组添加数据
        //解法1:遍历一维数组arr得到每个元素 依次添加二维数组
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) {
                x = i / 4;
                y = i % 4;
            }
            data[i / 4][i % 4] = arr[i];

        }

    }

    private void initImage() {
        this.getContentPane().removeAll();//删除已经出现的所有图片
        if (victory()
        ) {
            //显示胜利图标
            JLabel victory = new JLabel(new ImageIcon("C:\\Users\\13296\\Java code\\basic-code3\\JHC\\pitaya\\美女\\胜利图标.png"));
            victory.setBounds(350, 350, 182, 188);
            this.getContentPane().add(victory);

        }
        //统计步数的JL管理文字
        JLabel stepCount = new JLabel("步数:" + step);
        stepCount.setBounds(800, 0, 400, 400);
        stepCount.setForeground(Color.RED);
        stepCount.setFont(new Font("步数:", Font.PLAIN, 24));
        this.add(stepCount);

        //按照二维数组中管理的数据添加
        //外循环把内循环重复4次
        for (int i = 0; i < 4; i++) {
            //内循环在一行我要添加四张照片
            for (int j = 0; j < 4; j++) {  //C:\Users\13296\Java code\basic-code3\JHC\pitaya\美女
                //获取当前要加载图片的序号     "C:\\Users\\13296\\Java code\\basic-code3\\JHC\\pitaya\\jhc\\puzzle_pieces_renamed\\"+num+".jpg"
                int num = data[i][j];
                //创建一个JLable对象(管理容器)
                String imagePath = path + num + fileExtension;
                JLabel label = new JLabel(new ImageIcon(imagePath));
                System.out.println(path + num + fileExtension);
                //指定小图片的位置(添加前指定 不然默认在C位)
                label.setBounds(232 * j, 221 * i, 232, 221);
                //给图片添加边框分界线
                label.setBorder(new BevelBorder(1));
                //把管理容器添加在界面中
                //this.add(label);
                this.getContentPane().add(label);


                //刷新界面
                this.getContentPane().repaint();

            }
        }


        //初始化图片
        //创建一个图片的ImageIcon对象(小图片对象)
        //ImageIcon icon = new ImageIcon("C:/Users/13296/Desktop/pintu/14.jpg");

        //创建2-15


    }

    private void initJMenuBar() {
        //创建整个的菜单对象
        JMenuBar menuBar = new JMenuBar();
        //创建菜单上面的两个选项对象(功能 关于我们)
        JMenu functionJmeu = new JMenu("功能");
        JMenu aboutJmeu = new JMenu("关于我们");
        JMenu replacImage = new JMenu("更换图片");
        JMenu progress = new JMenu("进度");

        //将每一个选项下面的条目正确添加在选项中 其中(重新游戏 重新登录  关闭游戏 条目在功能选项卡)
        //公众号在关于我们选项卡
        functionJmeu.add(replayItem);
        functionJmeu.add(reLoginItem);
        functionJmeu.add(closeItem);


        aboutJmeu.add(accounItem);
        //添加读档和存档条目
        saveJMenu.add(saveJMenu0);
        saveJMenu.add(saveJMenu1);
        saveJMenu.add(saveJMenu2);
        saveJMenu.add(saveJMenu3);
        saveJMenu.add(saveJMenu4);

        loadJMenu.add(loadJMenu0);
        loadJMenu.add(loadJMenu1);
        loadJMenu.add(loadJMenu2);
        loadJMenu.add(loadJMenu3);
        loadJMenu.add(loadJMenu4);


        //将菜单的两个选项添加在菜单中
        replacImage.add(beautifulGirl);
        replacImage.add(jinx);
        replacImage.add(handsomeBoy);

        //将读档和存档条目加入进度选项
        progress.add(saveJMenu);
        progress.add(loadJMenu);


        menuBar.add(functionJmeu);
        menuBar.add(aboutJmeu);
        menuBar.add(replacImage);
        menuBar.add(progress);
        //给条目绑定事件
        replayItem.addActionListener(this);
        reLoginItem.addActionListener(this);
        closeItem.addActionListener(this);
        accounItem.addActionListener(this);
        beautifulGirl.addActionListener(this);
        jinx.addActionListener(this);
        handsomeBoy.addActionListener(this);
        saveJMenu0.addActionListener(this);
        saveJMenu1.addActionListener(this);
        saveJMenu2.addActionListener(this);
        saveJMenu3.addActionListener(this);
        saveJMenu4.addActionListener(this);
        loadJMenu0.addActionListener(this);
        loadJMenu1.addActionListener(this);
        loadJMenu2.addActionListener(this);
        loadJMenu3.addActionListener(this);
        loadJMenu4.addActionListener(this);

        //读取存档信息,修改菜单展示内容
        getgameInfo();


        //给整个界面设置菜单 让它有
        this.setJMenuBar(menuBar);
    }

    private void initJFrame() {
        this.setSize(944, 944);//设置宽高长度
        this.setTitle("拼图小游戏");//设置小标题
        this.setAlwaysOnTop(true);//永久让他OnTop
        this.setLocationRelativeTo(null);//永久让他居中
        this.setDefaultCloseOperation(3);//关闭方式
        this.setLayout(null);//取消默认居中放置
        // 在窗口显示之后，获取拼图板的实际大小
        this.addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentResized(java.awt.event.ComponentEvent evt) {
                int width = getContentPane().getWidth();  // 获取实际内容区域的宽度
                int height = getContentPane().getHeight();  // 获取实际内容区域的高度
                System.out.println("拼图区域宽度: " + width + ", 高度: " + height);
            }
        });
        //给整个界面添加键盘监听


        this.addKeyListener(this);
        playBackgroundMusic("C:\\Users\\13296\\Desktop\\copyexo\\r\\vv.wav");


    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        //按下不松的时候调用这个方法
        int keyCode = e.getKeyCode();
        if (keyCode == 32) {
            //把界面中所有的图片全部删除
            this.getContentPane().removeAll();
            //加载完整图片
            JLabel allphoto = new JLabel(new ImageIcon(path + "all" + fileExtension));
            this.getContentPane().add(allphoto);
            allphoto.setBounds(0, 0, 930, 884);
            this.getContentPane().repaint();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        //判断是否胜利 胜利了就不可以继续按上下左右了
        if (victory()) {
            return;
        }
        //对上 下 左 右 判断
        //左37 上38 右39 下40
        int keyCode = e.getKeyCode();
        if (keyCode == 37) {
            if (y == 3) {
                return;
            }//表示空白格下面无格子了直接return
            //向左移动
            //逻辑 把空白右边的往左移动
            //x,y (空白坐标)
            //x,y+1(要移动格子坐标)
            //把空白方块下面的数字赋值给空白方块
            data[x][y] = data[x][y + 1];
            data[x][y + 1] = 0;
            y++;
            step++;
            initImage();
            //移动一次 计数器自增1
        } else if (keyCode == 38) {
            if (x == 3) {
                return;
            }
            //向上移动
            //逻辑 把空白方块下面的数字往上移动
            //x,y (空白坐标)
            //x+1,y(要移动格子坐标)
            //把空白方块下面的数字赋值给空白方块
            data[x][y] = data[x + 1][y];
            data[x + 1][y] = 0;
            x++;
            //调用方法按照新的坐标加载图片
            step++;
            initImage();

        } else if (keyCode == 39) {
            if (y == 0) {
                return;
            }
            //向右移动
            //逻辑 把空白左边的往右移动
            //x,y (空白坐标)
            //x,y-1(要移动格子坐标)
            //把空白方块下面的数字赋值给空白方块
            data[x][y] = data[x][y - 1];
            data[x][y - 1] = 0;
            y--;
            step++;
            initImage();
        } else if (keyCode == 40) {
            if (x == 0) {
                return;
            }
            //向下移动
            //逻辑 把空白方块上面的数字往下移动
            //x,y (空白坐标)
            //x-1,y(要移动格子坐标)
            //把空白方块下面的数字赋值给空白方块
            data[x][y] = data[x - 1][y];
            data[x - 1][y] = 0;
            x--;
            //调用方法按照新的坐标加载图片}
            step++;
            initImage();

        } else if (keyCode == 32) {
            initImage();
        }
        //作弊监听的按键
        else if (
                keyCode == 86
        ) {
            data = new int[][]{
                    {1, 2, 3, 4},
                    {5, 6, 7, 8},
                    {9, 10, 11, 12},
                    {13, 14, 15, 0},

            };

            initImage();

        }

    }

    public boolean victory() {
        //判断data和win数组是不是相同
        //如果全部相同 返回true 反之false
        for (int i = 0; i < data.length; i++) {
            //i表示二维数组data的索引
            //data[i]表示元素每个一维数组
            for (int j = 0; j < data[i].length; j++) {
                //如果有一个不一样 就直接终止循环返回false
                if (data[i][j] != win[i][j]) {
                    return false;
                }

            }
        }
        return true;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();
        if (source == replayItem) {
            System.out.println("重开游戏");
            //再次打乱二维数组的数据
            initData();
            //计步器清零
            step = 0;
            //重新加载图片
            initImage();

        } else if (source == reLoginItem) {
            System.out.println("重新登录");
            //关闭当前界面
            this.setVisible(false);
            //打开登录界面
            new LoginJFram();
        } else if (source == closeItem) {
            System.out.println("关闭游戏");
            //直接关闭虚拟机就行
            System.exit(0);
        } else if (source == accounItem) {
            System.out.println("弹出公众号");
            //创建一个弹框对象啊
            JDialog dialog = new JDialog();
            //给他命名
            dialog.setTitle("添加管理员的微信");
            /*这里用配置文件的方式添加路径方便代码维护*/
            Properties ts=new Properties();
            try {
                ts.load(new FileReader("C:\\Users\\13296\\Java code\\basic-code3\\JHC\\pitaya\\UI\\gzh.properties"));
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }//配置文件的数据已经读取到集合中了
            //获取图片路径
            String path =(String) ts.get("gzh");
            //创建管理图片的容器对象
            JLabel gzh = new JLabel(new ImageIcon(path));
            //设置位置和宽高
            gzh.setBounds(0, 0, 300, 400);
            //把图片添加在弹框里面啊
            dialog.getContentPane().add(gzh);
            //给弹框设置大小
            dialog.setSize(300, 400);
            //让弹框置顶
            dialog.setAlwaysOnTop(true);
            //让它居中
            dialog.setLocationRelativeTo(null);
            //弹框不关闭就无法操作下面的界面
            dialog.setModal(true);
            //让它显示出来啊

            dialog.setVisible(true);
        } else if (source == jinx) {
            path = "C:\\Users\\13296\\Java code\\basic-code3\\JHC\\pitaya\\JJX\\";
            fileExtension = ".png";
            System.out.println("路径已更新为: " + path + "和扩展名: " + fileExtension);
            initImage();
        } else if (source == handsomeBoy) {
            path = "C:\\Users\\13296\\Java code\\basic-code3\\JHC\\pitaya\\JJXf\\";
            fileExtension = ".png";
            System.out.println("路径已更新为: " + path + "和扩展名: " + fileExtension);
            initImage();
        } else if (source == beautifulGirl) {
            path = "C:\\Users\\13296\\Java code\\basic-code3\\JHC\\pitaya\\美女\\";
            fileExtension = ".jpg";
            System.out.println("路径已更新为: " + path + "和扩展名: " + fileExtension);
            initImage();
        } else if (source == saveJMenu0 || source == saveJMenu1 || source == saveJMenu2 || source == saveJMenu3 || source == saveJMenu4) {
            System.out.println("存档");
            //用序列化流把游戏进度数据写到本地文件中
            JMenuItem item = (JMenuItem) source;
            String text = item.getText();
            int icon = text.charAt(2) - '0';
            //System.out.println("C:\\Users\\13296\\Desktop\\123\\游戏存档\\save"+icon+".data");

            try {
                ObjectOutputStream bs = new ObjectOutputStream(new FileOutputStream("C:\\Users\\13296\\Desktop\\123\\游戏存档\\save" + icon + ".data"));
                GameInfo gi = new GameInfo(data, x, y, path, step);
                bs.writeObject(gi);
                bs.close();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
            //修改存档item上的展示信息
            //存档0(xxx步)
            item.setText("存档" + icon + "(" + step + "步)");
            //修改读档item上的展示信息
            loadJMenu.getItem(icon).setText("读档" + icon + "(" + step + "步)");
        } else if (source == loadJMenu0 || source == loadJMenu1 || source == loadJMenu2 || source == loadJMenu3 || source == loadJMenu4) {
            System.out.println("读档");
            JMenuItem item = (JMenuItem) source;
            String text = item.getText();
            int icon = text.charAt(2) - '0';
            GameInfo o = null;
            //可以到本地文件中去读取数据
            try {
                ObjectInputStream bb = new ObjectInputStream(new FileInputStream("C:\\Users\\13296\\Desktop\\123\\游戏存档\\save" + icon + ".data"));
                o = (GameInfo) bb.readObject();
                bb.close();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            } catch (ClassNotFoundException ex) {
                throw new RuntimeException(ex);
            }
            data = o.getDate();
            x = o.getX();
            y = o.getY();
            path = o.getPath();
            step = o.getStep();
            //重新刷新界面加载图片
            initImage();

        }
    }

    public static void main(String[] args) {
        new GameJFram();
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

    public void getgameInfo() {
        /**这里不知道为什么还没调试好**/
        // 1. 创建File对象表示所有存档所在的文件夹
        File folder = new File("C:\\Users\\13296\\Desktop\\123\\学习资料");
        File[] files = folder.listFiles();  // 获取文件夹中所有文件

        // 2. 确保文件夹不为空
        if (files != null) {
            for (File file : files) {
                if (file.isFile() && file.getName().endsWith(".data")) {  // 只读取 .data 文件
                    try (ObjectInputStream os = new ObjectInputStream(new FileInputStream(file))) {
                        GameInfo gi = (GameInfo) os.readObject();  // 读取 GameInfo 对象
                        int step1 = gi.getStep();  // 获取步数
                        System.out.println("读取的存档：" + file.getName() + " 步数: " + step1);  // 打印存档信息

                        // 获取文件名并提取存档编号
                        String fileName = file.getName();
                        int index = Integer.parseInt(fileName.substring(4, 5));  // 获取存档编号

                        // 更新存档菜单项显示文本
                        saveJMenu.getItem(index).setText("存档" + index + "(" + step1 + "步)");
                        loadJMenu.getItem(index).setText("读档" + index + "(" + step1 + "步)");

                    } catch (IOException | ClassNotFoundException e) {
                        e.printStackTrace();
                    }
                }
            }
        } else {
            System.out.println("指定路径下没有文件！");
        }

        // 强制刷新菜单
        saveJMenu.revalidate();
        loadJMenu.revalidate();
        saveJMenu.repaint();
        loadJMenu.repaint();
    }


}