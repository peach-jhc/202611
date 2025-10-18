package 网络编程;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class 知识点14 {
    public static void main(String[] args) throws IOException {
        //TCP接受对象(服务端)
        //1.创建对象ServerSocker对象
        ServerSocket ss = new ServerSocket(10001);
        //2.监听客户端连接
        Socket accept = ss.accept();//死等客户端连接 如果没有就卡死在这里
        //3.从连接通道中获取输入流读取数据
        InputStream is = accept.getInputStream();
        InputStreamReader isr = new InputStreamReader(is);
        BufferedReader br = new BufferedReader(isr);
        int b;
        while ((b = br.read()) != -1) {
            System.out.print((char) b);
        }
        //释放资源

        accept.close();
        ss.close();


    }
}
