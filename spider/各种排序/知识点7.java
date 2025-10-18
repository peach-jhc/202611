package 各种排序;

import java.util.Arrays;
import java.util.Comparator;

public class 知识点7 {
    public static void main(String[] args) {
        //写一个数组定义对象,属性有年纪 姓名 身高
        //Arrays中的sort方法排序:年纪大小排序,年纪一样按身高,身高一样按字母顺序排序

        //比较字符可以用s1.compareTo(s2)方法 会返回一个int,负数表示s1小于s2反之
        gifFriends A = new gifFriends(19,"Apple",166);
        gifFriends B = new gifFriends(19,"Blackberry",167);
        gifFriends C = new gifFriends(20,"Coke",168);
        gifFriends D = new gifFriends(21,"DDrx",170);
        gifFriends E = new gifFriends(21,"Egg",171);
        gifFriends[]array = {A, B, C, D, E, D};
        //利用Arrays中的sort方法排序
        Arrays.sort(array,new Comparator<gifFriends>() {
            @Override
            public int compare(gifFriends o1, gifFriends o2) {
                //年纪大小排序,年纪一样按身高,身高一样按字母顺序排序
                double i = o1.getAge() - o2.getAge();//年纪小的在前面

                i=i==0?o1.getHeight()- o2.getHeight():i;//年纪一样身高高的在前面

                i=i==0?o1.getName().compareTo(o2.getName()):i;//身高一样首字母小的在前面
                if (i==0){return 0;}else if (i>0){return 1;}
                return -1;
            }
        });
        //展示数组内容
        System.out.println(Arrays.toString(array));


    }
}
class gifFriends{
    private int age;
    private String name;
    private int height;


    public gifFriends() {
    }

    public gifFriends(int age, String name, int height) {
        this.age = age;
        this.name = name;
        this.height = height;
    }

    /**
     * 获取
     * @return age
     */
    public int getAge() {
        return age;
    }

    /**
     * 设置
     * @param age
     */
    public void setAge(int age) {
        this.age = age;
    }

    /**
     * 获取
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * 设置
     * @param name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * 获取
     * @return height
     */
    public int getHeight() {
        return height;
    }

    /**
     * 设置
     * @param height
     */
    public void setHeight(int height) {
        this.height = height;
    }

    public String toString() {
        return "各种排序.gifFriends{age = " + age + ", name = " + name + ", height = " + height + "}";
    }
}
