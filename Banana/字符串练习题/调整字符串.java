package 字符串练习题;

public class 调整字符串 {
    public static void main(String[] args) {
        //给定两个字符串A'B
        //把A最左边的字符移动到最右边
        //若干次移动A==B就返回true 不能匹配返回false
        String A="abcde";
        String B="bcdea";

        boolean result=check( A, B);
        System.out.println(result);


    }
    //我要写个方法 让字符 按要求旋转 返回一个旋转后的字符串
    public static String rotate(String str){
        //如果涉及修改 用subString截取再拼接 或者把字符串弄成数组
        //调整之后再把字符数组转换成字符串
        char first = str.charAt(0);//获取第一个
        String end=str.substring(1);
        String newString=end+first;
        return newString;

    }
    //我要写个方法判断旋转A的结果和B是不是一样的
    public static boolean check(String A,String B){
        for (int i = 0; i < A.length(); i++) {
            String c=rotate(A);
            if(c.equals(B)){return true;}
        }return false;
    }//
}
