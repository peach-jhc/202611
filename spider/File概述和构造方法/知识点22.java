package File概述和构造方法;

import java.io.File;

public class 知识点22 {
    public static void main(String[] args) {
        xxx(new File("C:\\Users\\13296\\Desktop\\exo"));

    }

    public static void xxx(File file){
        long x=0;
        File[] files = file.listFiles();
        for (File f : files) {
            if (f.isFile()) {
                x=x+file.length();
            }else{
                xxx(f);
            }
        }System.out.println(x);
    }
}
