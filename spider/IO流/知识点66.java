package IO流;

import cn.hutool.core.io.FileUtil;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;

public class 知识点66 {
    public static void main(String[] args) {
        /*
        * Huttol:别人写的代码很多包 是个好包
        * file:根据参数创建一个file对象
        * touch:根据参数创建文件,没有父亲路径也不报错,它也创建
        *
        * writeLines:把集合中的数据写出在文件中,覆盖模式
        * appendLines:把集合中的数据写出在文件中,续写模式
        * readLines:指定字符编码,把文件中数据,读到集合中
        * readUtf8Lines:按照UTF-8形式,把文件中的数据,读到集合中
        *
        * */
        File file = FileUtil.file("D\\", "aaa\\", "ddd\\", "a.txt");
        System.out.println(file.getAbsolutePath());

        FileUtil.touch("C:\\Users\\13296\\Desktop\\123\\学习资料\\傻逼\\touch.txt");


        ArrayList<String> list = new ArrayList<>();
        list.add("吉航程真帅");
        list.add("吉航程真猛");
        list.add("吉航程真行");

        FileUtil.writeLines(list,
                "C:\\Users\\13296\\Desktop\\123\\学习资料\\傻逼\\touch.txt",
                "UTF-8");  //写了  覆盖了


        FileUtil.appendLines(list,
                "C:\\Users\\13296\\Desktop\\123\\学习资料\\傻逼\\touch.txt",
                "UTF-8");//写了 追加

        List<String> list1 = FileUtil.readLines("C:\\Users\\13296\\Desktop\\123\\学习资料\\傻逼\\touch.txt",
                "UTF-8");//读取内容放入集合返回给你
        System.out.println(list1);



    }
}
