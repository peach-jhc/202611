package 网络编程;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class 知识点20 {
    public static void main(String[] args) throws IOException {
        //客户端:发送数据 接收端反馈消息且打印
        //服务端:接收数据且打印,再反馈给客户端消息

        //这是服务端

        //1.创建服务端对象
        ServerSocket ss = new ServerSocket(49000);
        //2.等待客户端连接
        Socket accept = ss.accept();
        //3.获取输入流读取数据
        BufferedReader br = new BufferedReader(new InputStreamReader(accept.getInputStream()));
       int b;
       //read()会在通道里读取数据 但是必须有结束标记 否则它会一直在read()这里等待其他数据
        while ((b=br.read()) != -1) {
            System.out.print((char)b);
        }

        //4.回写数据给客户端
        String str="我也认为吉航程是大帅哥啊";
        OutputStream outputStream = accept.getOutputStream();
        outputStream.write(str.getBytes());
        //5.释放资源
        accept.close();
        ss.close();


    }
}
