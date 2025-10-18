package final关键字.包;

public class Test {
    public static void main(String[] args) {
        Student s1 = new Student("吉航程",23);//不需要导包 因为test和Student类都在 package包下
        System.out.println(s1.getName()+" "+s1.getAge());
        System.out.println("===================");
        String s="ABC";//也不需要导包 因为字符串是java.lang包里的
        System.out.println(s);
        System.out.println("===================");

        Teacher teacher=new Teacher();//需要导包 因为Teacher类在包2中
        System.out.println(teacher.getName()+" "+teacher.getAge());
          //看不懂的时候可以把/**/删了运行一次就能看见导包
        System.out.println("===================");
        Teacher teacher1=new Teacher("吉航程",23,"男");//这是包1的Teacher类
        System.out.println(teacher.getName()+" "+teacher.getAge());

        //因为包1和包2的Teacher类重名 所以我使用包1Teacher不导包
        //使用包2的Teacher java也不给你导包 因为导包了 你写Teacher类java不知道是哪个包的Teacher类
        final关键字.包2.Teacher T=new final关键字.包2.Teacher();//所以就是这个样子的 全类名的形式 包名+类名创建


    }
}
