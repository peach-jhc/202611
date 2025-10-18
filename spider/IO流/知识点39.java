package IO流;

import java.io.*;

public class 知识点39 {
    public static void main(String[] args) throws IOException {
        //序列化流,又称为对象操作输出流
        //可以把Java中的对象写在本地文件中
        //构造方法:ObjectOutputStream(OutPutStream out):把基本流包装成高级流
        //成员方法:writeObject():;把对象序列写入在文件中去

         //细节:如果直接写出会报NotSerializableException
        //解决方案:让JavaBean类实现Serializable接口





        //需求:把一个对象写在本地文件中

        //1.创建学生对象
        Student st=new Student("吉航程",23,"成都");
        //2.创建序列化流对象
        ObjectOutputStream oos=new ObjectOutputStream
                (new FileOutputStream
                        ("C:\\Users\\13296\\Desktop\\exo\\9.txt"));
        //3.写出数据
        oos.writeObject(st);
        oos.close();








    }

    //Serializable接口里没有抽象方法,叫做 标记型接口
    //特点:一旦实现了这个接口 表示这个JavaBean类可以被序列化
    //理解:一个商品的合格证
    static class Student implements Serializable {
        @Serial
        private static final long serialVersionUID = -627296209728421902L;
        String name;
        int age;
        private String address;

        public Student() {
        }

        public Student(String name, int age) {
            this.name = name;
            this.age = age;
        }

        public Student(String name, int age, String address) {
            this.name = name;
            this.age = age;
            this.address = address;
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
            return "Student{name = " + name + ", age = " + age + ", 地址 ="+address;
        }

        /**
         * 获取
         * @return address
         */
        public String getAddress() {
            return address;
        }

        /**
         * 设置
         * @param address
         */
        public void setAddress(String address) {
            this.address = address;
        }
    }
}
