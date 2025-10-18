package 网络编程;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class 知识点26 {
    public static void main(String[] args) throws IOException {
        //接受浏览器消息且打印
        //客户端:不需要
        //服务区:接受数据且打印

        ServerSocket ser=new ServerSocket(7171);
        Socket s=ser.accept();
        BufferedReader br=new BufferedReader(new InputStreamReader(s.getInputStream()));
        int b;
        while((b=br.read())!=-1){
            System.out.println((char)b);
        }
        s.close();
        ser.close();
        //客户端就是浏览器 有这个意思就行 为什么浏览器打不开我也不知道了
        //p191有个大作业 回头来看

}}
