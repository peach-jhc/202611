package 双列集合;

import java.util.*;

public class 知识点6 {
    public static void main(String[] args) {
        //存储学生对象且遍历
        //创建HashMap集合,键是学生对象,值是籍贯
        //要求存储三个元素,且遍历 同键则认为是同一个学生
        //核心:如果键位置是存储自定义对象,那么需要在类里重写hashCode()和equals()方法
        HashMap<st, String> map = new HashMap<>();
        st s1=new st("吉航程",23);
        st s2=new st("冯国梅",22);
        st s3=new st("妮妮",1);
        map.put(s1,"广安");
        map.put(s2,"宜宾");
        map.put(s3,"成都");
        map.put(s3,"成都");
        //Lambda表达式遍历
        System.out.println("-----------------");
        map.forEach((k,v)->{
            System.out.println(k+" "+v);
        });
        System.out.println("-----------------");
        //键找值,增强for循环遍历
        Set<st> sts = map.keySet();

       for(st st:sts){
            System.out.println(st+" "+map.get(st));
        }
        System.out.println("-----------------------");
        //键找值,迭代器遍历
        Iterator<st> iterator = sts.iterator();
       while(iterator.hasNext()){
           st next = iterator.next();
           System.out.println(next.getName()+" "+next.getAge()+" "+map.get(next));
       }
       System.out.println("-----------------------");
        //键找值,Lambda表达式遍历
        sts.forEach(st->{
            System.out.println(st+" "+map.get(st));
        })
        ;
    System.out.println("-----------------------");
        //键值对,增强for遍历
        Set<st> sts1 = map.keySet();
        for(st st:sts1){
            System.out.println(st+" "+map.get(st));
        }
        System.out.println("-----------------------");
        //键值对,迭代器遍历
        Iterator<st> iterator1 = sts1.iterator();
        while(iterator1.hasNext()){
            st next = iterator1.next();
            System.out.println(next.getName()+next.getAge()+" "+map.get(next));
        }
        System.out.println("-----------------------");
        //键值对,Lambda表达式遍历!
        sts1.forEach(st->{
            System.out.println(st+" "+map.get(st));
        })
                ;

    }
}
class st{
    private String Name;
    private int Age;

    public st() {
    }

    public st(String Name, int Age) {
        this.Name = Name;
        this.Age = Age;
    }

    /**
     * 获取
     * @return Name
     */
    public String getName() {
        return Name;
    }

    /**
     * 设置
     * @param Name
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * 获取
     * @return Age
     */
    public int getAge() {
        return Age;
    }

    /**
     * 设置
     * @param Age
     */
    public void setAge(int Age) {
        this.Age = Age;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        st st = (st) o;
        return Age == st.Age && Objects.equals(Name, st.Name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(Name, Age);
    }


    /*public String toString() {
        return "学生{Name = " + Name + ", Age = " + Age + "}";
    }*/
    public String toString() {
        return "学生{Name = " + Name + ", Age = " + Age + "}";
    }
}
