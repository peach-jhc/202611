package runtime;

import javax.imageio.ImageTranscoder;
import java.io.IOException;

public class 知识点 {
    public static void main(String[] args) throws IOException {
        //runtime:当前虚拟机的运行环境
        //不是静态的 只能获取对象再使用
        //getRuntime()

        //public void exit(int status):停止虚拟机运行
        //public int availableProcessors():获取CPU的线程数
        //public long maxMemory() JVM虚拟机能获得系统中总内存大小(单位b)
        //public long totalMemory() JVM已经获取系统内存总大小(单位b)
        //public long freeMemory() JVM剩余内存总大小(单位b)
        //public Process exec(String command) 运行cmd命令

        //要先获取对象 再使用这些方法 因为是私有化 所以你不能创建对象
        //只能用它指定的私有的对象getRuntime()对象去使用方法
        //格式 Runtime.getRuntime()....

       // Runtime.getRuntime().exit(1); 和system.exit();底层逻辑一样
        System.out.println(Runtime.getRuntime().availableProcessors());//获取CPU线程数
        System.out.println(Runtime.getRuntime().maxMemory()/1024/1024);//JVM能获得系统内存总大小
        System.out.println(Runtime.getRuntime().totalMemory()/1024/1024);//JVM已经获得的大小
        System.out.println(Runtime.getRuntime().freeMemory()/1024/1024);//JVM剩余内存的大小
        //运行CMD命令
        //shutdown:关机
        //加上参数才能执行
        // -s-t指定关键时间 单位秒
        //-a取消关机的操作
        //-r关机且重启
       // Runtime.getRuntime().exec("cmd /c start calc");

        //Runtime.getRuntime().exec("cmd /c start notepad");
        Runtime.getRuntime().exec("rundll32.exe user32.dll,LockWorkStation");


        Runtime.getRuntime().exec("shutdown -a");


    }
}
