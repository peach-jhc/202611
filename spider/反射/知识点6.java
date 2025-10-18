package 反射;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class 知识点6 {
    public static void main(String[] args) throws IOException {

        /*反射可以跟配置文件结合,动态创建对象,且调用方法*/

        //1.读取配置文件信息
        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream("C:\\Users\\13296\\Java code\\basic-code3\\JHC\\spider\\反射\\config.properties");
        prop.load(fis);
        fis.close();
        System.out.println(prop);

        //这里不知道为什么读的有问题 核心就是 比如有两个类 他们都方法这些不一样
        //读取配置文件的参数 然后运行 以后不用改代码只用改配置文件就可以切换老师类和学生类等等





    }
    class student{
        String name;
        int age;

        public student() {
        }

        public student(String name, int age) {
            this.name = name;
            this.age = age;
        }

        public void study(){
            System.out.println("学生在学习!");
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
            return "student{name = " + name + ", age = " + age + "}";
        }
    }
    class teacher{
        String name;
        int age;

        public teacher() {
        }

        public teacher(String name, int age) {
            this.name = name;
            this.age = age;
        }

        public void teach(){
            System.out.println("老师正在教书!");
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
            return "teacher{name = " + name + ", age = " + age + "}";
        }
    }
}
