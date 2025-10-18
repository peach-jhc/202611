package IO流;

import java.awt.*;
import java.io.*;
import java.util.Scanner;

public class 知识点77 {
    /*本地存储一个账号和密码,输入对就通过,错就不通过*/
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\13296\\Desktop\\123\\用户密码.txt"));
        String txt = br.readLine();
        System.out.println(txt);
        String[] split = txt.split("&");
        String[] split1 = split[0].split("=");
        String user=split1[1];
        String[] split2 = split[1].split("=");
        String key=split2[1];
        System.out.println(user);
        System.out.println(key);
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入用户名");
        String str = sc.nextLine();
        System.out.println("请输入您密码");
        String str1 = sc.nextLine();
        if (str.equals(user) && str1.equals(key)) {
            System.out.println("登录成功");
        }else{
            System.out.println("用户或密码错误请重试!");
        }
    }
}
