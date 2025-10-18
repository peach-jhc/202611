package 测试题;

public class 测试题复制数组 {
    public static void main(String[] args) {
        /*需求:定义 一个方法copyOfRange(int[],int from,int to)
        功能:将数组arr中从索引from(包含的)开始,到索引to结束(不包含)
        的元素复制到一个新的数组里,且返回
         */
        //1.定义原始数组
        int[]arr={1,2,3,4,5,6,7,8,9,1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20};
        //调用方法拷贝数组
        int[]copyArr=copyOfRange(arr,3,13);
        System.out.print("{");
        for (int i = 0; i < copyArr.length; i++) {

            System.out.print(copyArr[i]+",");

        }
        System.out.print("}");
    }
    public static int[] copyOfRange(int[]arr,int from,int to){
        //1.定义数组
        //静态:知道所有元素
        //动态:不知道元素,要存几个
        int[] newArr=new int[to-from];
        //伪造索引思想
        int index=0;
        //2.把原来数组arr form--arr to 对应的元素拷贝到newArr中就行
        for (int i = from; i < to; i++) {
            //数组赋值的格式:数组名[索引]=数据值;


            newArr[index]=arr[i];
            index++;
        }
        //3.把新数组返回
        return newArr ;


    }
}
