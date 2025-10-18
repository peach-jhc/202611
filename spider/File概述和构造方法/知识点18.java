package File概述和构造方法;

import java.io.File;

public class 知识点18 {
    public static void main(String[] args) {
        //找到本电脑中所有已docx结尾的文件夹
        //需要考虑子文件夹

        //递归思想
        //套路:
        //1进入文件夹
        //2遍历数组
        //3判断
        //4判断
get();
    }
    public static void getdocx(File str){
        //1进入文件夹
        File[] files = str.listFiles();
        //2遍历数组
        if(files != null){
            for (int i = 0; i < files.length; i++) {
                //3判断如果是文件就执行题目业务逻辑
                String name = files[i].getName();
                if(files[i].isFile()&&name.endsWith(".docx")){
                    System.out.println(files[i].getName());
                }
                else{
                    //4判断:如果是文件夹就递归
                    //参数一定要是str里面的文件夹
                    getdocx(files[i]);
                }

            }
        }

    }
    public static void get(){
        File[] files = File.listRoots();
        for(File f : files){
            getdocx(f);
        }
    }
}
