package 分块查找;

public class 知识点6 {
    public static void main(String[] args) {
        //分块查找
        //原则:前一块的最大数据小于后一块最小数据,快内无序,快间有序
        //原则:块数数量一般等于数字个数开根号 16个4块



        //实现步骤:
        //1. 创建数组blockArr存放每一块对象信息
        //2. 先查找blockArr确定要查找的数据属于哪一块
        //3.单独遍历这一块,找到num且返回num在arrx的位置
        int[]arrx={16,5,9,12, 21,18,
                32,23, 37,26,45,34,
                50,48,61,52,73,66};
        //1.把数据分几块
        //18 开根号 4.24块
        //18/4=4.5个元素

        Block b1=new Block(21,0,5);
        Block b2=new Block(45,6,11);
        Block b3=new Block(73,12,17);
        //定义数组用来管理这三个对象(索引表)
        Block[]arr={b1,b2,b3};
        //定义一个变量用来记录要查找的元素
        int number=30;
        //调用方法,传递索引表和数组,要查找的元素
        int num=getindex(arr,arrx,66);
        System.out.println(num);



    }
    public static int findIndexBlock(Block[] arr,int num ){
        //用来找num在第几块
        /*
        分块查找.Block b1=new 分块查找.Block(21,0,5);---0
        分块查找.Block b2=new 分块查找.Block(45,6,11);---1
        分块查找.Block b3=new 分块查找.Block(73,12,17);---2
        */
        //从0索引开始遍历BlockArr,如果num小于max,那么表示num在这一块中的
        for (int i = 0; i < arr.length; i++) {
            if(num<=arr[i].getMax()){return i;}
        }return -1;
    }
        //利用分快查找的原理,查找number的索引

    private static int getindex(Block[] arr, int[] arrx, int num) {
       //1.确定num是在那一块中
        int indexBlock = findIndexBlock(arr, num);
        if(indexBlock == -1){
            //如果indexBlock返回的是-1,表示num不在arrx中
            return -1;
        }
        //2.走到这里表示在arrx里面,获取这一块的starIndex和endIndex
        int starIndex=arr[indexBlock].getStartIndex();
        int endIndex=arr[indexBlock].getEndIndex();
        //3.遍历这一块,找到num,返回num在arrx中的索引位置
        for (int i = starIndex; i <=endIndex; i++) {
            if(arrx[i]==num){return i;}
        }return -1;
        }

    }




class Block{
    private int max;//最大值
    private int startIndex;//开始索引
    private int endIndex;//结束索引

    public Block() {
    }

    public Block(int max, int startIndex, int endIndex) {
        this.max = max;
        this.startIndex = startIndex;
        this.endIndex = endIndex;
    }

    /**
     * 获取
     * @return max
     */
    public int getMax() {
        return max;
    }

    /**
     * 设置
     * @param max
     */
    public void setMax(int max) {
        this.max = max;
    }

    /**
     * 获取
     * @return startIndex
     */
    public int getStartIndex() {
        return startIndex;
    }

    /**
     * 设置
     * @param startIndex
     */
    public void setStartIndex(int startIndex) {
        this.startIndex = startIndex;
    }

    /**
     * 获取
     * @return endIndex
     */
    public int getEndIndex() {
        return endIndex;
    }

    /**
     * 设置
     * @param endIndex
     */
    public void setEndIndex(int endIndex) {
        this.endIndex = endIndex;
    }

    public String toString() {
        return "分块查找.Block{max = " + max + ", startIndex = " + startIndex + ", endIndex = " + endIndex + "}";
    }
}
