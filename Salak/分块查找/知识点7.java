package 分块查找;

public class 知识点7 {
    public static void main(String[] args) {
        //分快查找的扩展
        //当一个数组无法满足分块查找的前提
        //无规律数据分块:Block类里属性多了一个min
        //且块之间范围不能有交集
        int[] arr = {27, 22, 30, 40, 36,
                13, 19, 16, 20,
                7, 10,
                43, 50, 49};
        block7 b3 = new block7(22,40,0,4);
        block7 b2 = new block7(13,20,5,8);
        block7 b1 = new block7(7,10,9,10);
        block7 b4 = new block7(43,50,11,13);
        block7[]arrx={b1,b2,b3,b4};
        int num=7;
        int number=getIndex(arr,arrx,num);
        System.out.println(number);

    }
    private static int find(block7[] arrx,int num){
        for(int i=0;i<arrx.length;i++){
            if(num<=arrx[i].getMax()&&num>=arrx[i].getMin()){
                return i;
            }
        }return -1;
    }

    private static int getIndex(int[] arr, block7[] arrx, int num) {
        int index = find(arrx, num);
        if(index==-1){return -1;}
        
        int startIndex = arrx[index].getStartIndex();
        int endIndex=arrx[index].getEndIndex();
        for (int i = startIndex; i <=endIndex; i++) {
            if(arr[i]==num){return i;}
        }return -1;

    }
}
class block7{
    private int min;
    private int max;
    private int startIndex;
    private int endIndex;

    public block7() {
    }

    public block7(int min, int max, int startIndex, int endIndex) {
        this.min = min;
        this.max = max;
        this.startIndex = startIndex;
        this.endIndex = endIndex;
    }

    /**
     * 获取
     * @return min
     */
    public int getMin() {
        return min;
    }

    /**
     * 设置
     * @param min
     */
    public void setMin(int min) {
        this.min = min;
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
        return "block{min = " + min + ", max = " + max + ", startIndex = " + startIndex + ", endIndex = " + endIndex + "}";
    }
}
