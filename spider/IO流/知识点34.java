package IO流;

import java.io.*;

public class 知识点34 {
    public static void main(String[] args) throws IOException {
        //计数器count在 内存中 使用经常会被限制
        //使用把count转移在文件里 然后更改文件的数字就可以有一个
        //不被限制的计数器了

        BufferedReader br = new BufferedReader
                (new FileReader("C:\\" +
                        "Users\\13296\\Java co" +
                "de\\basic-code3\\JHC\\spi" +
                "der\\IO流\\test计数器.txt"));
        int count=Integer.parseInt(br.readLine());
        count++;

br.close();
if(count<=3){
    System.out.println
            ("本次第"+count+"次免费使用"+"剩余"+(3-count)+"次使用机会");
}else{
    System.out.println("免费次数已用完,请注册会员后在使用");
}
BufferedWriter bis=new BufferedWriter(new FileWriter("C:\\" +
        "Users\\13296\\Java co" +
        "de\\basic-code3\\JHC\\spi" +
        "der\\IO流\\test计数器.txt"));
bis.write(count+"");
        bis.close();
    }
}
