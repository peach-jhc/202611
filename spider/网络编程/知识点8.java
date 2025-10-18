package 网络编程;

import java.io.IOException;
import java.net.*;
import java.util.Scanner;

public class 知识点8 {
    public static void main(String[] args) throws IOException {
        /* UDP发送数据: 数据源于键盘录入,直到输入886发送数据结束 */

        // 1. 创建 DatagramSocket 发送端对象
        DatagramSocket ds = new DatagramSocket();

        // 2. 打包数据
        Scanner sc = new Scanner(System.in);
        InetAddress address = InetAddress.getByName("127.0.0.1");
        int port = 10087;

        System.out.println("请输入您要说的话（输入 886 退出）：");

        while (true) {
            String input = sc.nextLine();  // 每次读取新的用户输入

            if ("886".equals(input)) {
                System.out.println("发送端已退出...");
                break;
            }

            byte[] bytes = input.getBytes();
            DatagramPacket dp = new DatagramPacket(bytes, bytes.length, address, port);

            // 3. 发送数据
            ds.send(dp);
        }

        // 4. 释放资源
        ds.close();
        sc.close();
    }
}
