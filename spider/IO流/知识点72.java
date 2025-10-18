package IO流;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;
/*
* 需求:在本地文件存储了班级同学的信息,每个信息占一行(爬的数据)
* 格式为:张三-男-23
* 需求通过程序实现随机点名
* */
public class 知识点72 {
    public static void main(String[] args) throws IOException {
        //1.读取数据一次读一行
        BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\13296\\Desktop\\123\\name.txt"));
        String x;
        ArrayList<String> list = new ArrayList<>();
       while ((x=br.readLine())!=null) {
           list.add(x);//把数据添加在集合里
       }
       br.close();
        ArrayList<String> callsomeone = callsomeone(list, 1);
        System.out.println(callsomeone);


    }
    /*
    * 作用:用来随机点名
    * 参数:集合,点名次数
    * 返回值:被点到的同学的集合
    * */
    public static ArrayList<String> callsomeone(ArrayList<String> list, int n) {
        ArrayList<String> result = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            Collections.shuffle(list);//打乱集合
            String string = list.get(0);
            String[] split = string.split("-");
            result.add(split[0]);
        }
        return result;
    }

}
