package 仓库库存练习题;

public class GodsTest {
    public static void main(String[] args) {
        //1.创建一个数组
        Gods[]arr = new Gods[3];
        //2.创建三个商品对象
        Gods g1 = new Gods("001","华为p40",5999,100);
        Gods g2 = new Gods("002","保温杯",227,50);
        Gods g3 = new Gods("003","枸杞",15,70);
        //3.把商品添加到数组里
        arr[0] = g1;
        arr[1] = g2;
        arr[2] = g3;
        //4.验证
        for (int i = 0; i < arr.length; i++) {
            //i表示索引 arr[i]才是元素
            Gods goods = arr[i];
            System.out.println(goods.getID()+","+goods.getName()+","+goods.getPrice()+","+goods.getCount());
        }
    }
}
