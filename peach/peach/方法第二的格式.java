public class 方法第二的格式 {

    public static void main(String[] args) {
        //目标:掌握带参数的方法的调用和定义
        method(10,20);//实参
        //这里小括号里的数的类型要和下面定义的类型一样
        //也就是说形参和实参要一样对应的
    }
    //public static void 方法名(参数1,参数2){.....}
    public static void method(int number1,int number2){//形参
        int result=number1+number2;
        System.out.println(result);
    }
}
