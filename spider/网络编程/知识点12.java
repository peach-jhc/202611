package 网络编程;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;
import java.sql.SQLOutput;

public class 知识点12 {
    public static void main(String[] args) throws IOException {
        //组播接收端
        //创建MulticastSocket接受对象
        MulticastSocket socket = new MulticastSocket(10000);
        //多了一步 就是要把本机添加在244.0.0.1这个组播地址中
        InetAddress byName = InetAddress.getByName("224.0.0.1");
        socket.joinGroup(byName);

        //创建DatagramPacket数据包对象接收数据
        byte[] buffer = new byte[1024];
        DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
        //接收数据
        socket.receive(packet);
        //解析数据
        String ip = packet.getAddress().getHostAddress();
        int port = packet.getPort();
        byte[] bytes = packet.getData();
        int length = packet.getLength();
        System.out.println("ip为"+ip);
        System.out.println("端口号为"+port);
        System.out.println(new String(bytes,0,length));
        //释放资源
        socket.close();
    }
}
