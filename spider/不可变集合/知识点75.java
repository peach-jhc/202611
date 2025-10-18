package 不可变集合;

import java.util.ArrayList;
import java.util.Collections;
import java.util.function.Function;
import java.util.stream.Stream;

public class 知识点75 {
    public static void main(String[] args) {
        //现在有两个ArrayList集合 分别存储6个男演员名字和年纪 和6个女演员名字和年纪
        //例如 娜娜,30
        /*
         * 要求完成如下操作
         * 1.男演员只要名字为三个字的前两个人
         * 2.女演员只要名字为杨的,且不要第一个
         * 3.把过滤后的男演员和女演员合并一起
         * 4.将上一步的演员封装在Actor对象中
         * 5.将所有演员都存在List集合中
         * 备注:演员类Actor 属性有:name age
         *
         *
         * 男演员:"蔡徐坤,24","吴亦凡,25","李小龙,26","成龙,27","欧豪,28","祁同伟,30"
         * 女演员:"赵丽颖,35","杨颖,36","高圆圆,43","杨紫,31","刘诗诗,35","杨幂,33"
         * */
        ArrayList<String> girlList = new ArrayList<>();
        ArrayList<String> boyList = new ArrayList<>();
        Collections.addAll(girlList, "赵丽颖,35", "杨颖,36", "高圆圆,43", "杨紫,31", "刘诗诗,35", "杨幂,33");
        Collections.addAll(boyList, "蔡徐坤,24", "吴亦凡,25", "李小龙,26", "成龙,27", "欧豪,28", "祁同伟,30");

        //男演员只要名字为3个字的前两个人
        boyList.stream().filter(s -> s.split(",")[0].length() == 3).limit(2).forEach(System.out::println);
        System.out.println("=========");
        //女演员只要姓杨的,且不要第一个
        girlList.stream().filter(s -> s.startsWith("杨")).skip(1).forEach(System.out::println);
        System.out.println("=========");
        //将上面两个合并在一起
        Stream.concat(boyList.stream().filter(s -> s.split(",")[0].length() == 3).limit(2), girlList.stream().filter(s -> s.startsWith("杨")).skip(1)).forEach(System.out::println);
        System.out.println("=========");
        //将上一步的演员封装在Actor对象中
        /*Stream.concat(boyList.stream().filter(s -> s.split(",")[0].length() == 3).limit(2), girlList.stream().filter(s -> s.startsWith("杨")).skip(1)).map(new Function<String, Actor>() {
            @Override
            public Actor apply(String s) {
                String name=s.split(",")[0];
                int age=Integer.parseInt(s.split(",")[1]);
                return new Actor(name,age);
            }匿名内部类写法
        }).forEach(System.out::println);*/
        //Lambda写法
        Stream.concat(boyList.stream().filter(s -> s.split(",")[0].length() == 3).limit(2), girlList.stream().filter(s -> s.startsWith("杨")).skip(1)).map(x->new Actor(x.split(",")[0],Integer.parseInt(x.split(",")[1]))).forEach(System.out::println);




    }
    static class Actor{
        private String name;
        private int age;

        public Actor() {
        }

        public Actor(String name, int age) {
            this.name = name;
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

        public String toString() {
            return "Actor{ 名字:" + name + "  年纪: " + age + "}";
        }
    }
}
