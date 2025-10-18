package IO流;

import java.io.*;

public class 知识点43 {
    public static void main(String[] args) throws IOException {
        /*
        * 需求:将多个自定义文对象序列化文件中,但是对象的个数不确定,反序列化的时候该怎么读?
        *
        *
        * */
        baby b1 = new baby("fgm",23,158);
        baby b2 = new baby("cz",23,158);
        baby b3 = new baby("wf",23,168);

        ObjectOutputStream oos = new
                ObjectOutputStream
                (new FileOutputStream
                        ("C:\\Users\\13296" +
                                "\\Desktop\\exo\\10.txt"));
        oos.writeObject(b1);
        oos.writeObject(b2);
        oos.writeObject(b3);
        oos.close();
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
