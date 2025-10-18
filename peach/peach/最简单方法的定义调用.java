public class 最简单方法的定义调用 {
    public static void main(String[] args) {
        playGame();   playGame();
    } //方法是程序中最小的执行单元
        //重复的代码,或者具有独立功能的代码可以抽取在方法中
        //可以提高代码复用性 可以代码可维护性


        //方法的定义:把代码打包在一起
        //调用:方法不得自己运行,要手动调用这些打包在一起的代码

        //方法的定义:
        /*最简单的:public static boid 方法名(){
         方法体(就是打包起来的起码)}*/

        //调用:方法名();
        //先定义在调用
        //例子
        //目标:掌握最简单的方法定义和调用格式
        //定义一个方法
        public static void playGame(){
            System.out.println("选人物");
            System.out.println("准备开局");
            System.out.println("对线");
            System.out.println("崩盘");
            System.out.println("骂队友");
            System.out.println("送人头");
            System.out.println("GG");

        }





    }

