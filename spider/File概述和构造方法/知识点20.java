package File概述和构造方法;

import java.io.File;
import java.sql.SQLOutput;

public class 知识点20 {
    public static void main(String[] args) {
        //统计一个文件夹每种文件的个数且打印
        //不需要考虑其子文件夹
        //格式 txt:3个
        // 全局变量统计文件数量
int[]arr=new int[3];
statistics(arr,new File("C:\\Users\\13296\\Desktop\\exo"));
        System.out.println("txt文件为:"+ arr[0]+"docx文件为:"+  arr[1]+"jpg文件为:"+ arr[2]);


    }
    public static void statistics(int[]arr,File f){

        File[] files = f.listFiles();
        for(File file : files){
            if(file.isFile()){
                if(file.getName().endsWith(".txt")){
                    arr[0]++;
                }
                if(file.getName().endsWith(".docx")){
                    arr[1]++;
                }
                if(file.getName().endsWith(".jpg")){
                    arr[2]++;
                }
            }else{
                statistics(arr,file);
            }
        }

    }
}
