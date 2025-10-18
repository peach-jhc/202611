package 网络编程;

import java.io.*;
import java.net.Socket;

public class 知识点19 {
    public static void main(String[] args) throws IOException {
        //客户端:发送数据 接收端反馈消息且打印
        //服务端:接收数据且打印,再反馈给客户端消息

        //这是客户端

        //创建客户端对象
        Socket socket = new Socket("127.0.0.1",49000);
        //写出数据
        String str="吉航程是个大帅哥啊";
        OutputStream outputStream = socket.getOutputStream();
        outputStream.write(str.getBytes());
        //写一个结束标记
        socket.shutdownOutput();
        //接受服务端回写的数据
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        int b;
        while ((b = bufferedReader.read()) != -1) {
            System.out.print((char) b);
        }



        //释放资源
        socket.close();


    }
}
