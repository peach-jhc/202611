package IO流;

import java.io.*;
import java.util.ArrayList;

public class 知识点47 {
    public static void main(String[] args) throws IOException {
        //这样读的方式不好
        //因为你有可能不知道到底写了好多个对象
        //读少了读不完 读多了要报错

        ///所以规定,先把对象装入Arraylist集合中
        //因为Arraylist也满足序列化

        //然后在循环读出这个集合就行  代码改写
        知识点43.baby b1 = new 知识点43.baby("fgm",23,158);
        知识点43.baby b2 = new 知识点43.baby("cz",23,158);
        知识点43.baby b3 = new 知识点43.baby("wf",23,168);

        ArrayList< 知识点43.baby> qr=new ArrayList<>();
        qr.add(b1);
        qr.add(b2);
        qr.add(b3);
      ObjectOutputStream oos=new ObjectOutputStream(new FileOutputStream("C:\\Users\\13296" +
              "\\Desktop\\exo\\15.txt"));
      oos.writeObject(qr);
    }
    static class baby implements Serializable {

        @Serial
        private static final long serialVersionUID = 6642002114340451984L;
        private String name;
        private int age;
        private int height;

        public baby() {
        }

        public baby(String name, int age, int height) {
            this.name = name;
            this.age = age;
            this.height = height;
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
            return "baby{name = " + name + ", age = " + age + ", height = " + height + "}";
        }
    }
}

