import java.util.Random;

public class test {
    public static void main(String[] args) {
        //需求:把一个一维数组的数据:0-15打乱顺序
         //然后按照4个一组的方式添加在二维数组里面
        //创建数组
        int[]arr={0,1,2,3,4,5,6,7,8,9,10,11,12,13,14,15};
        //打乱数组
        Random rand=new Random();
        for (int i = 0; i < arr.length; i++) {
            int x=rand.nextInt(arr.length);
            int y=arr[i];
            arr[i]=arr[x];
            arr[x]=y;
        }
        //遍历数组
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");

        }    System.out.println();
        //创建一个二维数组
        int[][]data=new int[4]
                [4];
        //给二维数组添加数据
        //解法1:遍历一维数组arr得到每个元素 依次添加二维数组
        for (int i = 0; i < arr.length; i++) {
            data[i /4][i%4]=arr[i];
        }
        //遍历二维数组data
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                System.out.print(data[i][j]+"   ");
            }
            System.out.println();
        }

    }
}
