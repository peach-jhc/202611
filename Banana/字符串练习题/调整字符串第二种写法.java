package 字符串练习题;

public class 调整字符串第二种写法 {
    public static void main(String[] args) {
        //把字符串弄成数组调整之后再把字符数组转换成字符串
        String A = "abcde";
        String B = "cdeab";
       boolean result= check( A,  B);
       System.out.println(result);

    }
    //我要写个方法让A字符串旋转
    public static String rotate(String A) {
        char[] arr = A.toCharArray();
        char first = arr[0];
        for (int i = 1; i < A.length(); i++) {
            arr[i-1] = arr[i];
        }arr[arr.length-1] = first;
        return new String(arr);
    }
    //写一个旋转了A和B比较的方法
    public static boolean check(String A, String B) {
        for (int i = 0; i < A.length(); i++) {
            A=rotate(A);
            if(A.equals(B)){return true;}
        }return false;
    }

}
