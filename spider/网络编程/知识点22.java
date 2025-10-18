package 网络编程;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class 知识点22 {
    public static void main(String[] args) throws IOException {
        // 服务器
        // 1. 创建服务端对象
        ServerSocket ss = new ServerSocket(49001);
        System.out.println("服务器启动，等待客户端连接...");

        // 2. 等待客户端连接
        Socket accept = ss.accept();
        System.out.println("客户端连接成功，开始接收文件...");

        // 3. 读取数据并保存在本地文件中
        BufferedInputStream bis = new BufferedInputStream(accept.getInputStream());
        BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream("C:\\Users\\13296\\Java code\\basic-code3\\JHC\\spider\\网络编程\\xx.png"));
        byte[] b = new byte[1024];
        int len;
        while ((len = bis.read(b)) != -1) {
            bos.write(b, 0, len);
        }
        bos.flush();
        System.out.println("文件上传完成，开始发送回馈...");

        // 4. 回写数据给客户端
        BufferedWriter br = new BufferedWriter(new OutputStreamWriter(accept.getOutputStream()));
        br.write("上传成功");
        br.newLine();
        br.flush();
        System.out.println("回馈消息发送完毕");

        // 5. 释放资源
        br.close();
        bos.close();
        bis.close();
        accept.close();
        ss.close();
        System.out.println("服务器已关闭连接");
    }
}
