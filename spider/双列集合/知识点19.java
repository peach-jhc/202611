package 双列集合;

import java.util.*;

public class 知识点19 {
    public static void main(String[] args) {
        //有N个人 点名,点到了不允许再点到 如果都点完了开启下一轮点名

        //思路:需要两个集合 一个放元素,一个空 然后用remove方法 点一个 ⛰️删一个
        //新集合添加一个
        int count=1;
        Scanner sc = new Scanner(System.in);

       while(true){
           ArrayList<String> list = new ArrayList<>();
           Collections.addAll(list,"吉航程","冯国梅","吉妮妮","黄燕飞","吉中华","吉培瑞");
           ArrayList<String> list1 = new ArrayList<>();
           int size = list.size();
           Random random = new Random();
           for (int i = 0; i < size; i++) {
               int i1 = random.nextInt(list.size());
               String remove = list.remove(i1);
               list1.add(remove);
               System.out.println(remove);
           }
           list.addAll(list1);
           list1.clear();
           int i = count + 1;
           System.out.println("第"+count+"轮点名完毕,如需要开启第"+i+"轮点名请输入提示字符");
           count++;
           System.out.println("提示字符"+count);

           String string = sc.nextLine();
           if(!string.equals(String.valueOf(count))){
               System.out.println("输入字符有误,程序终止");break;
           }

       }








    }
}
