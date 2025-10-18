import java.util.Random;

public class Random学习 {
    public static void main(String[] args) {
        //导包:找到Random
        //创建对象:开始用Random
        //生成随机数:包头不包尾
        /*Random rand = new Random();
        for (int i = 0; i < 100; i++) {
            int umber=rand.nextInt();
            System.out.println(umber);
        }*/


        //秘诀:生成任意数到任意数
        //生成7~15
        //头尾都-x 使其是从0开始 这里就是-7 0~8
        //最终结果,再让尾巴+1 0~9
        //加上原本减去那个值7~16
        Random rand = new Random();

        for (int i = 0; i < 100; i++) {
            int all=rand.nextInt(9)+7;
            System.out.println(all);
        }

    }
}
