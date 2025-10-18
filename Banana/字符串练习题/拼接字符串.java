package 字符串练习题;

public class 拼接字符串 {
    public static void main(String[] args) {
        //定义一个方法 让数组变成[1,2,3,.....]
        //1.定义数组
        int[]arr={1,2,3,4,5,6,7,8,9};
        String str=arrToString(arr);
        System.out.println(str);

    }
    public static String arrToString(int[] arr) {
        StringBuffer sb = new StringBuffer();
        sb.append("[");
        for (int i = 0; i < arr.length; i++) {
            if (i == arr.length - 1) {
                sb.append(arr[i]);
            }else{sb.append(arr[i]+",");}
        }sb.append("]");return sb.toString();
    }
}
