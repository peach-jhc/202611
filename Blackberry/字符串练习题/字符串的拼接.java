package 字符串练习题;

public class 字符串的拼接 {
    public static void main(String[] args) {
        //定义一个方法,把int数组中的数据按照指定的格式拼接返回一个字符串
        //调用方法,打印输出在控制台上
        int[]arr={1,2,3,4,5};
        String newRreult=arrToString(arr);
        System.out.println(newRreult);


    }

    //我要定义一个方法遍历数组且拼接成一个新的字符串
    //我需要一个数组
    //需要返回拼接后的字符串
    public static String arrToString(int[]arr){
        if(arr==null){return "";}
        if(arr.length==0){
            return "[]";
            //代码执行到这里表示数组不是空 也不是长度为0的
        }String result="[";
        for (int i = 0; i < arr.length; i++) {
            //i索引 arr[i]数组里的元素
            if(i<arr.length-1){ result=result+arr[i]+",";}
            if(i==arr.length-1){ result=result+arr[i];}

        }result= result+"]";return result;
    }

}
