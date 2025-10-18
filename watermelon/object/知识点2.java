package object;


public class 知识点2 {
    public static void main(String[] args) {
        //public boolean equals(object obj) 比较两个对象是否相等
        student s1=new student("吉航程",23);
        student s2=new student("吉航程",23);

        System.out.println(s1.equals(s2));//false 这里是比较的地址值
        //如果你比对象的属性值是否相同
        //在子类里面重写equals方法

        //运行结果true是因为我在stdent里重写了equals方法
        //重写之后的equals方法比较的就是对象内部的属性值

        //小结:没有重写equals方法默认使用的就是父类object方法中的 比较的是对象的地址值
        //如果子类重写了equals方法它比较的就是对象内部的属性值


        String s="123";
        StringBuilder sb=new StringBuilder(s);
        System.out.println(s.equals(sb));//false
        //是s调用的equals,s是String类的
        //看源码 String类的equals先看是不是字符串 再比较内部属性
        //sb不是字符串 所以直接返回false
        System.out.println(sb.equals(s));//false
        //这里是sb调用的equals,sb是StringBuilder
        //StringBuilder没有equals方法 所以这里调用的是object方法
        //object方法比较的是两个==对象的地址值
        //所以也是false返回
    }
}
