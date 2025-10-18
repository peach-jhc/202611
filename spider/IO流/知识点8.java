package IO流;

import java.io.FileInputStream;
import java.io.IOException;

public class 知识点8 {
    public static void main(String[] args) throws IOException {
        //copy很慢 因为一次只读一个字节
        //read(byte[]buffer):这个方法一次读多个字节 尽可能装满数组

        //abcdeff
        FileInputStream fis = new FileInputStream("C:\\Users\\13296\\" +
                "Java code\\basic-code3\\JHC\\" +
                "spider\\IO流\\test.txt");
        byte[]arr = new byte[2];//数组长度为2
        int read = fis.read(arr);//读了几个字节
        System.out.println(read);//2
        String str = new String(arr, 0, read);
        System.out.println(str);//ab


        byte[]arr1 = new byte[2];//数组长度为2
        int read1 = fis.read(arr);//读了几个字节
        System.out.println(read1);//2
        String str1 = new String(arr, 0, read1);
        System.out.println(str1);//cd

        byte[]arr2 = new byte[2];//数组长度为2
        int read2 = fis.read(arr);//读了几个字节
        System.out.println(read2);//2
        String str2 = new String(arr, 0, read1);
        System.out.println(str2);//ef

        byte[]arr3 = new byte[2];//数组长度为2
        int read3 = fis.read(arr);//读了几个字节
        System.out.println(read3);//1
        String str3 = new String(arr, 0, read3);
        System.out.println(str3);//f


        //总结:如果不规定String str=new String(arr)这一句
        //那么最后一次打印有可能出错 所以最好的规定起始索引和结束索引

    }
}
