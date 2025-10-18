package IO流;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class 知识点15 {
    public static void main(String[] args) throws IOException {
        //用带参数的read()读取

        //创建对象
        FileReader fr = new FileReader("C:\\Users\\13296\\" +
                "Java code\\basic-code3\\JHC\\spider\\" +
                "IO流\\test1.txt");
        //读取数据
        //带参数的read()方法:空参read()+强转
        char[]arr = new char[2];
        int len;
        while((len=fr.read(arr))!=-1)
        {
            System.out.print(new String(arr,0,len));
        }
        fr.close();

    }
}
