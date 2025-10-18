package IO流;

import javax.xml.transform.Source;
import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

public class 知识点32 {
    public static void main(String[] args) throws IOException {
        //出师表打乱顺序 把他恢复

        //读出数据
        BufferedReader bis = new BufferedReader
                (new FileReader("C:\\Users\\13296\\Java code" +
                        "\\basic-code3" +
                "\\JHC\\spider\\IO流\\test出师表.txt"));
        String s;
        ArrayList<String> list = new ArrayList<String>();
        while((s=bis.readLine())!=null)
        {
            list.add(s);
        }
        bis.close();
        //排序:按照序号排 递增
        Collections.sort(list,new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                int l = Integer.parseInt(o1.split("\\.")[0]);
                int v = Integer.parseInt(o2.split("\\.")[0]);
                return l-v;
            }
        });

        //写入
        BufferedWriter bos = new BufferedWriter
                (new FileWriter("C:\\Users\\13296\\Java code" +
                        "\\basic-code3" +
                        "\\JHC\\spider\\IO流\\test完整版出师表.txt"));

        for(String str:list)
        {
            bos.write(str);
            bos.newLine();
        }
bos.close();
        System.out.println("出师表整理完成!");
    }
}
