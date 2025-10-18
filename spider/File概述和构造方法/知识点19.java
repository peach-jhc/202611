package File概述和构造方法;

import java.io.File;

public class 知识点19 {
    public static void main(String[] args) {
        File file=new File("C:\\Users\\13296\\Desktop\\exo\\1234");
        delete(file);
        delete(new File("C:\\Users\\13296\\Desktop\\exo\\123"));
    }

    public static void delete(File f){
        File[] files = f.listFiles();
        if(files!=null){
            for (File file : files) {
                if (file.isFile()) {
                    file.delete();
                }else  {
                    delete(file);
                }

            }
            f.delete();
        }
    }
}
