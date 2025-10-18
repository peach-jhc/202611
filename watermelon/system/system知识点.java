package system;

public class system知识点 {
    public static void main(String[] args) {
        //system是一个工具类 提供了系统相关的方法
        //System.exit();停止虚拟机运行
        //时间原点1970.1.1 8.0.0am
        //system.currenTimeMillis() 返回当前系统时间毫秒值
        //System.arraycopy();拷贝数组
        //一样的静态修饰 用类名就可以调用了

        //方法形参: 0表示当前虚拟机正常停止 非0表示告诉虚拟机当前是异常停止
        //需要程序停止的时候就用它
        //System.exit(1);
        System.out.println("卧槽尼玛");

        //System.out.println(System.currentTimeMillis());
        //它可以在程序开始的时候 和结束的时候来统计程序跑了好久
        long start = System.currentTimeMillis();
        for (int i = 0; i < 7; i++) {
            System.out.println(i);
        }
        long end = System.currentTimeMillis();
        System.out.println(end - start);
        System.out.println("............................");

        //拷贝数组
        int[]arr = new int[10];
        for (int i = 0; i < 10; i++) {
            arr[i] = i;
        }
        int[]arr1 = new int[10];
        //参数1:数据源
        //参数2:数据源第几个开始拷贝
        //参数3:拷贝到新数组的那个索引开始
        //参数4:拷贝几个
        System.arraycopy(arr,1,arr1,4,3);
        for (int i = 0; i < arr1.length; i++) {
            System.out.println(arr1[i]);
        }
        //额外扩展在system3




    }
}
