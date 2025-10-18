package 字符串练习题;

public class 手机号屏蔽 {
    public static void main(String[] args) {
        //String substring(int beginIndex,int endlndex)字符串截取
        //注意:包头不包尾,包左不包右 只有返回值才是截取的小串
        //String substring(int beginIndex)截取到末尾

         //1.获取一个手机号码
        String phonenumber="18090277177";
        //2.截取前面三位
       String number= phonenumber.substring(0,3);
       System.out.println(number);
       //3.截取号码后面四位
        String umber=phonenumber.substring(7);
        System.out.println(umber);
        String NEWnumber=number+"****"+umber;
        System.out.println(NEWnumber);

    }
}
