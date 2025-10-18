package IO流;

import java.io.*;
import java.util.Scanner;

public class 知识点79 {
    /*本地存储一个账号和密码,输入对就通过,错就不通过*/
    /*有个次数,连续输入三次就锁定账号*/
    //   user=1329643709&password=99jhcfm&count=0
    public static void main(String[] args) throws IOException {

        while (true) {
            // 读取文件
            BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\13296\\Desktop\\123\\用户密码1.txt"));
            String txt = br.readLine();
            br.close();

            // 解析文件内容
            String[] split = txt.split("&");//账号 密码 次数
            String[] split1 = split[0].split("="); // 账号
            String user = split1[1];
            String[] split2 = split[1].split("="); // 密码
            String key = split2[1];
            String[] split3 = split[2].split("="); // 次数
            int count = Integer.parseInt(split3[1]);

            Scanner sc = new Scanner(System.in);

            if (count < 3) {
                System.out.println("请输入用户名");
                String str = sc.nextLine();
                System.out.println("请输入密码");
                String str1 = sc.nextLine();

                // 判断用户名和密码是否正确
                if (str.equals(user) && str1.equals(key)) {
                    System.out.println("登录成功");

                    // 成功登录，重置count为0并更新文件
                    BufferedWriter bs = new BufferedWriter(new FileWriter("C:\\Users\\13296\\Desktop\\123\\用户密码1.txt"));
                    bs.write("user=" + user + "&password=" + key + "&count=0");
                    bs.close();
                    break;  // 退出循环，登录成功
                } else {
                    System.out.println("用户名或密码错误，请重试!");

                    // 错误输入，更新错误次数并写入文件
                    count++;
                    BufferedWriter bs = new BufferedWriter(new FileWriter("C:\\Users\\13296\\Desktop\\123\\用户密码1.txt"));
                    bs.write("user=" + user + "&password=" + key + "&count=" + count);
                    bs.close();
                }
            } else {
                System.out.println("连续多次输入错误，账号已锁定!!");
                break;  // 锁定账号，退出循环
            }
        }
    }
}
