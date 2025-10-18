package IO流;

import java.io.*;
import java.util.*;

public class 知识点33 {
    public static void main(String[] args) throws IOException {
        //出师表打乱顺序 把他恢复

        //读出数据
        BufferedReader bis = new BufferedReader
                (new FileReader("C:\\Users\\13296\\Java code" +
                        "\\basic-code3" +
                        "\\JHC\\spider\\IO流\\test出师表.txt"));
        String s;
        TreeMap<Integer, String> map = new TreeMap<>();
     while ((s = bis.readLine()) != null) {
         String[] split = s.split("\\.");

         map.put(Integer.parseInt(split[0]), split[1]);
     }
     bis.close();
     BufferedWriter bos=new BufferedWriter(new FileWriter("C:\\Users\\13296\\Java code" +
             "\\basic-code3" +
             "\\JHC\\spider\\IO流\\test完整版出师表2.txt"));

        Set<Map.Entry<Integer, String>> entries = map.entrySet();
        for (Map.Entry<Integer, String> entry : entries) {
            String value = entry.getValue();
            bos.write(value);
            bos.newLine();
        }
        bos.close();
        System.out.println("出师表整理完成!");
    }
}
