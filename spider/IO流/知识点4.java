package IO流;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;

public class 知识点4 {
    public static void main(String[] args) throws IOException {
        //FileOutputStream想换行写 想续写 怎么办?
        //换行:两句中写一个换行符就行 w:\r\n m:\r L:\n
        //其实写一个也能识别 Java会自动补全  建议写完嘛
        //续写:创建对象的,第二个参数是续写开关 默认false 想续写打开就行

        File file=new File("C:\\Users\\13296\\" +
                "Java code\\basic-code3\\JHC\\" +
                "spider\\IO流\\test1.txt");
        FileOutputStream fos=new FileOutputStream(file,true);
        String str="吉航程早日月入千万";
        byte[] bytes = str.getBytes();
        String str1="长生不老";
        byte[] bytes1 = str1.getBytes();
        String str3="\r\n";
        byte[] bytes3 = str3.getBytes();



        fos.write(bytes);
        fos.write(bytes3);
        fos.write(bytes1);
        fos.close();
    }
}
