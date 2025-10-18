package 网络编程;

import java.net.InetAddress;
import java.net.UnknownHostException;

public class 知识点4 {
    public static void main(String[] args) throws UnknownHostException {
        //inetAddress类
        //getByName():确定主机名称的id地址,主机名称可以是机器名称,也可以是ip地址
        //getHostName():获取此ip地址的主机名
        //String getHostAddress():返回文本线程中的IP地址字符串

        //1.获取InetAddress的对象
        //ip的对象 一台电脑的对象
        InetAddress byName = InetAddress.getByName("peach");
        System.out.println(byName);//192.168.9.104

        String hostName = byName.getHostName();
        System.out.println(hostName);

        String hostAddress = byName.getHostAddress();
        System.out.println(hostAddress);
    }
}
