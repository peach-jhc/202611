package IO流;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class 知识点25 {
    public static void main(String[] args)throws IOException {
        //创建字符缓冲输入流对象
        BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\13296\\Java code\\basic-code3\\JHC\\spider\\IO流\\test1.txt"));
        //2.循环读取数据
      String x;
      while ((x = br.readLine()) != null) {
          System.out.println(x);
      }

        br.close();
    }
}
