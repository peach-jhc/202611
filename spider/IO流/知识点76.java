package IO流;

import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;

public class 知识点76 {
    public static void main(String[] args) throws IOException {
        /*带权重的随机,每次点到的概率下降一半
        * 如果10个人A被连续点到五次的概率为 1/10 1/10*0.5 ....
        * */
        //1.把本地文件读出来 放入Student类的集合管理
        ArrayList<student> students = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\13296\\Desktop\\123\\probability.txt"));
        String line;
        while((line=br.readLine())!=null){
            String[] arr = line.split("-");
            student stu=new student(arr[0],Integer.parseInt(arr[1]),arr[2],Double.parseDouble(arr[3]));
            students.add(stu);
        }
        br.close();
        System.out.println("学生的信息:"+students);


        //2.计算总权重(分母)
        double weight=0;
        for(student stu:students){
            weight=weight+stu.getProbability();
        }
        ///System.out.println(weight);//分母


        //3.计算出每一个人的概率 分子/分母
        double[]arr=new double[students.size()];
        int x=0;
        for (student stu : students) {
            arr[x]= stu.getProbability() / weight;
            x++;

        }
       System.out.println("学个学生的概率:"+Arrays.toString(arr));//概率
        //[0.1, 0.1, 0.1, 0.1, 0.1, 0.1, 0.1, 0.1, 0.1, 0.1]

        //4.计算每个人的权重范围 例如:小红:0~0.1
        for (int i = 1; i < arr.length; i++) {
            arr[i]=arr[i-1]+arr[i];
        }
        System.out.println("学生的权重范围"+Arrays.toString(arr));
        //[0.1, 0.2, 0.30000000000000004, 0.4, 0.5, 0.6, 0.7, 0.7999999999999999, 0.8999999999999999, 0.9999999999999999]


        //5.随机抽取 获取0~1.0之间的随机数
        double random = Math.random();
        ///System.out.println(random);
        //判断random在arr中的位置(二分查找)
        //返回值-插入点-1
        int i = Arrays.binarySearch(arr, random);
        //-i-1返回random应该在arr的位置
        int A=-i-1;
       ///System.out.println(A);
        student stu = students.get(A);
        System.out.println(stu);


        //6.修改当前学生的权重
        double v = stu.getProbability()/2;
        stu.setProbability(v);
        System.out.println(students);


        //7.把集合中的数据写到文件中
        BufferedWriter bs=new BufferedWriter(new FileWriter("C:\\Users\\13296\\Desktop\\123\\probability1.txt"));
        for (student stu1 : students) {
            bs.write(stu1.toString());
            bs.newLine();

        }bs.close();


    }



    /*
    * 定义JavaBean类管理在本地文件读取的数据
    * */
    public  static  class student {
        String name;
        int age;
        String gender;
        double probability;


        public student() {
        }

        public student(String name, int age, String gender, double probability) {
            this.name = name;
            this.age = age;
            this.gender = gender;
            this.probability = probability;
        }

        /**
         * 获取
         *
         * @return name
         */
        public String getName() {
            return name;
        }

        /**
         * 设置
         *
         * @param name
         */
        public void setName(String name) {
            this.name = name;
        }

        /**
         * 获取
         *
         * @return age
         */
        public int getAge() {
            return age;
        }

        /**
         * 设置
         *
         * @param age
         */
        public void setAge(int age) {
            this.age = age;
        }

        /**
         * 获取
         *
         * @return gender
         */
        public String getGender() {
            return gender;
        }

        /**
         * 设置
         *
         * @param gender
         */
        public void setGender(String gender) {
            this.gender = gender;
        }

        /**
         * 获取
         *
         * @return probability
         */
        public double getProbability() {
            return probability;
        }

        /**
         * 设置
         *
         * @param probability
         */
        public void setProbability(double probability) {
            this.probability = probability;
        }

        public String toString() {
            return this.name+"-"+this.age+"-"+this.gender+"-"+this.probability;
        }
    }}