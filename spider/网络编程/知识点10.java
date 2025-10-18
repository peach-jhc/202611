package 网络编程;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;

public class 知识点10 {
    public static void main(String[] args) throws IOException {
        //之前都是单播1对1:
        //组播1对多:组播地址224.0.0.0~239.255.255.255 我们只能用224.0.0.0~224.0.0.255
        //广播1对全部(群发):广播 就是把单播的ip地址改成255.255.255.255就可以让这个局域网所有的电脑接收数据就是广播

        //组播发送端

        //创建MulticastSocket对象
        MulticastSocket ms=new MulticastSocket();
        //打包数据
        String str="吉航程在学Java";
        byte[] bytes = str.getBytes();
        InetAddress byName = InetAddress.getByName("224.0.0.1");
        int port=10000;

        DatagramPacket packet=new DatagramPacket(bytes,bytes.length,byName,port);
        ms.send(packet);
        ms.close();
    }
}
