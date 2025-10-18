package 网络编程;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class 知识点17 {
    public static void main(String[] args) throws IOException {
        /*用TCP写一个聊天室*/
        //1.创建服务器绑定客户端
        ServerSocket ser=new ServerSocket(7177);
        //2.等待客户端来连接
        System.out.println("服务器已启动!");
        Socket accept = ser.accept();   
        //3.读取数据
        InputStreamReader isr=new InputStreamReader(accept.getInputStream());
        BufferedReader br=new BufferedReader(isr);
        String line;

        while((line=br.readLine())!=null){
            System.out.println(line);
        }
        //4.释放资源
        accept.close();
        ser.close();

    }
}
