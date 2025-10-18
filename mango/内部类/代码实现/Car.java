package 内部类.代码实现;

public class Car {
    private String CarName ;
    private int CarAge;
    private String CarColor;

    public void show(){
        System.out.println(CarName);
        Engine e=new Engine();//先创建内部类对象
        System.out.println(e.EngineName);//才能访问的
    }
    //内部类
    class Engine{
        private String EngineName;
        private int EngineYear;

        public void show(){
            System.out.println(EngineName);//访问内部类自己的没问题
            System.out.println(CarAge);//访问外部类也没问题 即使是private
        }
    }
}
