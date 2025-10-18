package 网络编程;

import java.io.*;
import java.net.Socket;

public class 知识点24 {
    public static void main(String[] args) throws IOException {
    //我想要服务器不停止 能接受很多用户上传照片
        //用多线程+循环

        //客户端
        Socket socket = new Socket("127.0.0.1", 49001);
        System.out.println("已连接到服务器");

        //读取本地文件的数据写在服务器里
        BufferedInputStream bis = new BufferedInputStream(new FileInputStream("C:\\Users\\13296\\Java code\\basic-code3\\JHC\\spider\\网络编程\\nn.png"));
        BufferedOutputStream bos = new BufferedOutputStream(socket.getOutputStream());
        byte[] buf = new byte[1024];
        int len;

        // 将文件发送给服务器
        while ((len = bis.read(buf)) != -1) {
            bos.write(buf, 0, len);
        }
        bos.flush();
        System.out.println("文件上传完毕，关闭输出流");

        // 写一个结束标记
        socket.shutdownOutput();

        // 接受服务端回写的数据
        BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        String line = br.readLine();
        System.out.println("服务器反馈: " + line);

        // 释放资源
        br.close();
        bos.close();
        bis.close();
        socket.close();
    }
}
