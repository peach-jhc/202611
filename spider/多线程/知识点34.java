package 多线程;

import javax.xml.transform.Source;
import java.util.ArrayList;
import java.util.Collections;

public class 知识点34 {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<Integer>();
        Collections.addAll(list,1000000,2000000,3000000,9999999,88888888,99999999);
        cjx c1 = new cjx(list);
        cjx c2 = new cjx(list);
        c1.start();
        c2.start();

    }
}
class cjx extends Thread{
    static  ArrayList<Integer> list;
    ArrayList<Integer> List=new ArrayList<>();
    public cjx(ArrayList<Integer> list) {this.list = list;}
    @Override
    public void run() {
        while(true){
            synchronized (cjx.class){
                if(list.size()==0){
                    int y=0;
                    for (int i = 0; i < List.size(); i++) {
                        y=y+List.get(i);
                    }
                    System.out.println(List);
                    System.out.println(getName()+"产生奖金总额为"+y+"美元");
                    break;
                }else{
                    Collections.shuffle(list);
                    int x=list.remove(0);
                    List.add(x);
                }
            }
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}