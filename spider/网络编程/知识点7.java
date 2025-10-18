package 网络编程;

import java.io.IOException;
import java.net.*;

public class 知识点7 {
    public static void main(String[] args) {
        DatagramSocket ds = null;
        try {
            // 1. 绑定 UDP 端口（改为 20000，和发送端匹配）
            ds = new DatagramSocket(20000);
            System.out.println("✅ UDP 服务器启动，监听端口 20000...");

            // 2. 设置超时时间（可选）
            ds.setSoTimeout(10000); // 10 秒超时，防止无限等待

            // 3. 创建数据包
            byte[] buf = new byte[1024];
            DatagramPacket dp = new DatagramPacket(buf, buf.length);

            // 4. 接收数据
            System.out.println("等待 UDP 数据...");
            ds.receive(dp); // 阻塞等待数据
            System.out.println("✅ UDP 数据包接收成功！");

            // 5. 解析数据
            byte[] data = dp.getData();
            int length = dp.getLength();
            InetAddress address = dp.getAddress();
            int port = dp.getPort();

            System.out.println("✅ 接收到数据：" + new String(data, 0, length));
            System.out.println("数据来自 IP：" + address.getHostAddress() + "，端口：" + port);

        } catch (SocketTimeoutException e) {
            System.out.println("❌ UDP 接收超时，没有数据。");
        } catch (IOException e) {
            System.out.println("❌ UDP 接收异常：" + e.getMessage());
        } finally {
            if (ds != null && !ds.isClosed()) {
                ds.close();
                System.out.println("UDP 服务器已关闭。");
            }
        }
    }
}

