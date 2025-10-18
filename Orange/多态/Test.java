package 多态;

public class Test {
    public static void main(String[] args) {
        Student s1 = new Student(   "吉航程",23);
        Teacher T=new Teacher();
        T.setName("冯国梅");
        T.setAge(22);
        Administrtor A=new Administrtor();
        A.setName("SB" +
                "");
        A.setAge(22);


        register(A);
        register(T);
        register(s1);
    }
    //我想要这个方法既能接受老师也可以接受学生和管理员
    //只能把参数写成这三个类型的父类
    public static void register(Person p){
        p.show();

    }
}
