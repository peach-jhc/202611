package 测试题;

public class 测试题变化数据 {
    public static void main(String[] args) {
        //定义一个数组存储1-10
        //如果是奇数,就将这个数扩大2倍
        //如果是偶数,就将这个数缩小2倍
        /*自己写的 半对
        int[]arr={1,2,3,4,5,6,7,8,9,10};

        for (int i = 0; i < arr.length; i++) {
            int x = arr[i];
            if(x%2==0){int b=x/2;System.out.println(arr[i]+"是一个奇数,所以扩大2倍为"+b);}
            else{int c=x*2;System.out.println(arr[i]+"是一个偶数,所以缩小2倍为"+c);} */
        int[]arr={1,2,3,4,5,6,7,8,9,10};

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] % 2 == 0) {arr[i]=arr[i]/2;}
            else{arr[i]=arr[i]*2;}


            }
        //一个循环只做一件事情!!!!!!!!!!汲取教训,,,,,,
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);



        }

    }
}
