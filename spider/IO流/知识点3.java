package IO流;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class 知识点3 {
    public static void main(String[] args) throws IOException {
        /*
        * write(int b):一次写一个字符
        * write(byte[] b):一次写一个字节数组的数据
        * write(byte[] b,int off,int len):一次写一个字节数组的部分数据
        * 参数1:数组 参数2:起始索引 参数3:len表示个数
        * arr 0 3 在arr数组里从0索引开始写入数据 一共写三个
        * */

        //        * write(int b):一次写一个字符
        File file = new File("C:\\Users\\13296\\Java code\\" +
                "basic-code3\\JHC\\spider\\IO流\\test15.txt");
        FileOutputStream fos=new FileOutputStream(file);
        fos.write(97);//a

        byte[]arr={98,99,100,101};//bcde
        fos.write(arr);

        fos.write(arr,0,2);//abcdebc





        fos.close();

    }
}
