package File概述和构造方法;

import java.io.File;

public class 知识点21 {
    public static void main(String[] args) {
        //统计文件夹大小
long[]arr=new long[1];
statistics(arr,new File("C:\\Users\\13296\\Desktop\\exo"));
        System.out.println(arr[0]/1024/1024);
    }
    public static void  statistics(long[]arr, File f){
        File[] files = f.listFiles();
        for(File file : files){
            if(file.isFile()){
                arr[0]=file.length()+ arr[0];
            }else{statistics(arr,file);}
        }
    }
}
