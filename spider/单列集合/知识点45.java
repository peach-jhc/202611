package 单列集合;

import java.util.Comparator;
import java.util.TreeSet;

public class 知识点45 {
    public static void main(String[] args) {
        //自己选择TreeSer排序方式
        String a="a";
        String b="nm";
        String c="b";
        String d="poi";
        String e="sys";
        TreeSet<String> set=new TreeSet<>(new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                int i = o1.length() - o2.length();
                if (i!=0) {return i;}else {return o1.compareTo(o2);}

            }
        });
        set.add(a);
        set.add(b);
        set.add(c);
        set.add(d);
        set.add(e);
        System.out.println(set);

    }
}
