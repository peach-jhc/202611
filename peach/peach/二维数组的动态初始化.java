public class 二维数组的动态初始化 {
    public static void main(String[] args) {
        //格式:数据类型[][]数组名=new数据类型[m][n];
        //m表示二维数组长度 n表示二维数组里的一维数组长度
        //int[][]arr=new int[2][3];
        int[][]arr=new int[2][3];
        arr[0][0]=1;//给二维数组赋值
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.println(arr[i][j]);
            }

        }
    }
}
