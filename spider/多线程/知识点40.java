package 多线程;

public class 知识点40 {
    public static void main(String[] args) {
        //最大并行数:几核几线程
        //向Java虚拟机返回可用处理器数目
        int i = Runtime.getRuntime().availableProcessors();
        System.out.println(i);//20线程
    }
}
