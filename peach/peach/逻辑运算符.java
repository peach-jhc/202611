public class 逻辑运算符 {
    public static void main(String[] args) {
        //  &且 两边都为真才是真
        System.out.println(true & true);//true
        System.out.println(true & false);//false
        System.out.println(false & false);//false
        System.out.println(false & true);//false
        //  |或者 两边都为假才是假
        System.out.println(true | true);//true
        System.out.println(true | false);//true
        System.out.println(false | false);//false
        System.out.println(false | true);//true
        // ^异或 相同false 不同true(民政局结婚案例理解)了解就行
        System.out.println(true ^ true);//false
        System.out.println(true ^ false);//true
        System.out.println(false ^ false);//false
        System.out.println(false ^ true);//true
        // ！取反 false变true true变false 要么写一次要么不写
        System.out.println(!true);//false
        System.out.println(!false);//true
        System.out.println(!false);//ture
        System.out.println(!true);//false
        System.out.println("....................................");
        //短路逻辑运算符
        //&& 与&运行结果一样 过程不一样 有短路效果 效率更高
        System.out.println(true && true);//true
        System.out.println(true && false);//false
        System.out.println(false && false);//false
        System.out.println(false && true);//false
        //|| 与|运行结果一样 过程不一样 有短路效果 效率更好
        System.out.println(true || true);//true
        System.out.println(true || false);//true
        System.out.println(false || false);//false
        System.out.println(false || true);//true
        /*总结:短路逻辑复具有短路效果 如果左边的表达式可以判定最终结果
        那就忽略右边的表达式直接出结果*/
        //案例
        int a = 5;
        int b = 2;
        boolean c = ++a <= 6 && b++ > 3;//false
        boolean d = a++ > 6 && b++ > 2;//false
        System.out.println(c);
        System.out.println(d);
        System.out.println(a);//7
        System.out.println(b);//3 想想为什么为3 因为电脑压根没读下面这个b++
        //比较&
        int m = 5;
        int n = 2;
        boolean o = ++m <= 6 & n++ > 3;//false
        boolean p = m++ > 6 & n++ > 2;//false
        System.out.println(o);
        System.out.println(p);
        System.out.println(m);//7
        System.out.println(n);//4 因为n++电脑读了
        //加小括号最先算


    }
}
