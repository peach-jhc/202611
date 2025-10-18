package 网络编程;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class 知识点25 {
    public static void main(String[] args) throws IOException {
        // 服务器

        //创建线程池
        ThreadPoolExecutor pool=new ThreadPoolExecutor(
                3,
                16,
                60,
                TimeUnit.SECONDS,
                new LinkedBlockingQueue<Runnable>(2),
                Executors.defaultThreadFactory(),
                new ThreadPoolExecutor.CallerRunsPolicy()
        );

        // 1. 创建服务端对象
        ServerSocket ss = new ServerSocket(49001);
        System.out.println("服务器启动，等待客户端连接...");



        while (true) {
            // 2. 等待客户端连接
            Socket accept = ss.accept();
            System.out.println("客户端连接成功，开始接收文件...");
            /*
            //开启一条线程
            // 一个用户对应一条线程
            new Thread(new pop(accept)).start();
            //但是你每次都要创建一个线程用了就丢了造成了资源浪费
            //更进一步可以创建线程池
            */
            //直接创建任务对象 把任务对象交给线程池就行
            pool.submit(new pop(accept));
        }

    }
}
class pop extends Thread {
    Socket accept;
    public pop(Socket accept){
       this.accept=accept;
    }
    @Override
    public void run() {
        try {
            // 3. 读取数据并保存在本地文件中
            BufferedInputStream bis = new BufferedInputStream(accept.getInputStream());
            UUID name=UUID.randomUUID();
            BufferedOutputStream bos =
                    new BufferedOutputStream
                            (new FileOutputStream
                                    ("C:\\Users\\13296\\Java code\\basic-code3\\JHC\\spider\\网络编程\\" +
                                            name+".png"));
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

        } catch (IOException e) {
            throw new RuntimeException(e);
        }finally {
            if (accept != null) {
                try {
                    accept.close();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }
}