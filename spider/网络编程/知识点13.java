package 网络编程;

import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;

public class 知识点13 {
    public static void main(String[] args) throws IOException {
        //TCP通信协议
        //通信之前必须保持连接已经建立
        //通过Socket产生IO流进行网络通信

        //TCP协议发送数据(客户端)
        //1.创建Socket对象
        //细节:在创建对象的同事会去连接服务端
        //如果连接不上,代码会报错
        Socket socket = new Socket("127.0.0.1",10001);
        //2.可以从连接对象中获取输出流
        OutputStream os = socket.getOutputStream();
        //3.写出数据
        os.write("aaa你好啊".getBytes());
        //4.释放资源
        os.close();
        socket.close();

    }
}
