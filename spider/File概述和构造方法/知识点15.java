package File概述和构造方法;

import java.io.File;
import java.io.FileFilter;
import java.io.FilenameFilter;
import java.util.Arrays;

public class 知识点15 {
    public static void main(String[] args) {
        //listFiles(FilenameFilter filter):利用文件名过滤器获取当前路径下的所有内容

        //与上个方法不一样的就是参数 一个是完整的 一个是父级+子级 =完整
        File f1=new File("C:\\Users\\13296\\Desktop\\exo");
        File[] files = f1.listFiles(new FilenameFilter() {
            @Override
            public boolean accept(File dir, String name) {
                File rc=new File(dir,name);
                return rc.isFile()&&name.endsWith(".txt");
            }
        });
        System.out.println(Arrays.toString(files));
    }
}
