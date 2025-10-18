public class 无限循环 {
    public static void main(String[] args) {
        //循环一直不停
        //for while dowhile

        //for(;;){System.out.println("学习");}
        //while(true){System.out.println("学习");} 这个 用的更多些
        //do{System.out.println("学习");}while(true)


        int a = 99;
        while (true) {
            ;
            while (true) {
                System.out.println(a);
                a++;
            }
        }
        //无限循环下面不能再写其他代码 因为永远用不到


    }
}
