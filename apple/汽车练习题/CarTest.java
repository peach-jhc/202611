package 汽车练习题;

import java.util.Scanner;

public class CarTest {


    public static void main(String[] args) {
        //1.创建数组用来存三个汽车对象
        Car[]arr = new Car[3];
        //2.创建汽车对象,数据来源于键盘录入
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < arr.length; i++) {
            //创建汽车对象
            Car car = new Car();
            //录入品牌
            System.out.println("请输入汽车品牌");
            String brand=sc.next();
            car.setBrand(brand);
            //录入价格
            System.out.println("请输入汽车价格");
            int price=sc.nextInt();
            car.setPrice(price);
            //录入颜色
            System.out.println("请输入汽车颜色");
            String color=sc.next();
            car.setColor(color);
            //把汽车对象添加在数组里
            arr[i]=car;
        }
        //3.遍历数组
        for (int i = 0; i < arr.length; i++) {
            Car car = arr[i];
            System.out.println(car.getBrand()+"  "+car.getPrice()+"  "+car.getColor());
        }
    }
}
