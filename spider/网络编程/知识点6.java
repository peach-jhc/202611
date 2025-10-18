package 网络编程;

import java.io.IOException;
import java.net.*;

public class 知识点6 {
    public static void main(String[] args) throws IOException {
        // 1. 创建 UDP 发送端的 DatagramSocket
        DatagramSocket socket = new DatagramSocket();

        // 2. 打包数据
        String str = "吉航程是一个大帅哥而且很聪明!!"; // 发送的数据
        byte[] bytes = str.getBytes(); // 转成 byte 数组
        InetAddress byName = InetAddress.getByName("192.168.9.104"); // 目标 IP

        int targetPort = 20000; // 目标端口
        DatagramPacket packet = new DatagramPacket(bytes, bytes.length, byName, targetPort);

        // 3. 发送数据
        System.out.println("准备发送 UDP 数据...");
        System.out.println("发送目标 IP：" + byName.getHostAddress());
        System.out.println("发送目标端口：" + targetPort);
        System.out.println("数据内容：" + new String(bytes));

        socket.send(packet);
        System.out.println("✅ UDP 数据包已发送！");

        // 4. 释放资源
        socket.close();
    }
}
