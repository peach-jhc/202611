public class 面向对象 {
    public static void main(String[] args) {
        //设计对象且使用
        //在java中,必须先设计类,才能获得对象
        /*public  class 类名{
          1.成员变量(代表属性,一般是名词)
          2.成员方法(代表行为,一般是动词)
          3.构造器(后面学习)
          4.代码块(后面学习)
          5.内部块(后面学习)
        }*/

    }

    public static class 测试题考试做女朋友 {
        public static void main(String[] args) {
            //小胖:如果你考第一我做你女朋友

            //分析:
            //1.定义小明的名次
            //2.对小明的定义判断 如果第一就在一起 如果没第一就不在一起
            int ranking=1;
            if (ranking==1) {
                System.out.println("我们在一起");

                //交通灯练习
                //分析1.定义红黄绿灯 红灯停 绿灯行 黄灯要减速
                //2.用if语句判断条件 再决定执行的语句
                boolean red=false;
                boolean yellow=false;
                boolean green=true;
                if(red){
                    System.out.println("stop!");
                }
                if(yellow){
                    System.out.println("slow!");

                }
                if (green){
                    System.out.println("GO!");
                }
            }
        }
    }
}
