package system;

public class system3 {
    public static void main(String[] args) {
        //细节:然后数据源数组和目的地数组都是基本数据类型,那么两者类型必须都保持一致,否则会报错的
        //比如int[]arr 不可以和double[]arr拷贝
       
        //细节1:拷贝的时候需要考虑数组长度 超出范围不然也会报错的
        //比如int[]arr=new int[10]拷贝到int[]arr1=new int[5]你要全部拷贝 也报错
        //细节2:如果1和2都是引用数据类型 那么子类类型可以赋值给父类类型
    }
}
