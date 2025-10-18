package 网络编程;

import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Scanner;

public class 知识点16 {
    public static void main(String[] args) throws IOException {
        /*用TCP写一个聊天室*/

        //1.创建Socket对象且连接服务器
        Socket skt = new Socket("127.0.0.1",7177);
        Scanner sc =new Scanner(System.in);
        OutputStream out = skt.getOutputStream();
        System.out.println("连接已建立");
        while (true) {
            //2.写出数据
            System.out.println("请输入你要发送的信息");

            String str = sc.nextLine();
            if ("拜拜".equals(str))
            {break;}

            out.write(str.getBytes());
            out.write("\n".getBytes());
            out.flush();
        }
        //释放资源
        skt.close();
    }
}
