public class 女朋友测试 {
    public static void main(String[] args) {
        //创建女朋友的对象
        GirlFriend gf1 = new GirlFriend();
        gf1.setName("小冯");
        gf1.setAge(18);
        gf1.setGender("御姐");
        System.out.println(gf1.getName());
        System.out.println(gf1.getAge());
        System.out.println(gf1.getGender());

        gf1.eat();
        gf1.sleep();
        System.out.println("=====================");
    }
}//大驼峰命名法:见名知意,首字母大写
//一个java文件可以定义多个类,但是只能有一个
//public修饰的,而且名字必须和java文件一样
//

//成员变量完整定义格式是:修饰符 数据类型 变量名称=初始化值;
//一般无需指定初始化值
