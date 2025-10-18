package 网络编程;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;

public class 知识点9 {
    public static void main(String[] args) throws IOException {
        //1.创建接收端对象
        DatagramSocket ds = new DatagramSocket(10087);
        //2.接受数据包
        byte[] buf = new byte[1024];
        DatagramPacket dp = new DatagramPacket(buf, buf.length);
        while (true) {
            ds.receive(dp);
            //3.解析数据包
            byte[] data = dp.getData();
            int length = dp.getLength();
            String hostAddress = dp.getAddress().getHostAddress();
            System.out.println("ip为" + hostAddress+"发送了"+new String(data,0,length)+"!");
        }

    }
}
