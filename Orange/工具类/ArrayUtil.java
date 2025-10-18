package 工具类;

public class ArrayUtil {
    //私有化构造方法
    //为了不让外界创建他的对象
    private    ArrayUtil(){};
    //定义为机台的 方便调用
    public  static  String printArray(int[] arr){
        StringBuffer sb = new StringBuffer();
        sb.append("[");
        for (int i = 0; i < arr.length; i++) {
            if(i == arr.length-1){
                sb.append(arr[i]+"]");
            }else {sb.append(arr[i]+",");}
            }return sb.toString();
    }
    public static double getAverage(int[] arr){
        double sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }sum/=arr.length;
        return sum;}
}
