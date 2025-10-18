package 单列集合;

import java.util.TreeSet;

public class 知识点44 {
    public static void main(String[] args) {
        //创建一个学生类 属性 年纪  姓名 语文成绩 数学成绩 英语成绩
        //创建五个同学,按照总分排 其次语文 数学 英语 年纪 名字首字母
        TreeSet<sbsb> set=new TreeSet<>();
        sbsb h1=new sbsb("peach",23,98,99,99);
        sbsb h2=new sbsb("keco",23,99,98,99);
        sbsb h3=new sbsb("coke",23,99,99,99);
        sbsb h4=new sbsb("phone",22,99,99,98);
        sbsb h5=new sbsb("pro",21,99,99,99);
        set.add(h1);
        set.add(h2);
        set.add(h3);
        set.add(h4);
        set.add(h5);
        //打印集合
       // System.out.println(set);报错
        //遍历
        set.forEach(System.out::println);




    }
}

class sbsb implements Comparable<sbsb>{
    private String name;
    private int age;
    private int ChineseScore;
    private int MathScore;
    private int EnglishScore;


    public sbsb() {
    }

    public sbsb(String name, int age, int ChineseScore, int MathScore, int EnglishScore) {
        this.name = name;
        this.age = age;
        this.ChineseScore = ChineseScore;
        this.MathScore = MathScore;
        this.EnglishScore = EnglishScore;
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
     * @return ChineseScore
     */
    public int getChineseScore() {
        return ChineseScore;
    }

    /**
     * 设置
     * @param ChineseScore
     */
    public void setChineseScore(int ChineseScore) {
        this.ChineseScore = ChineseScore;
    }

    /**
     * 获取
     * @return MathScore
     */
    public int getMathScore() {
        return MathScore;
    }

    /**
     * 设置
     * @param MathScore
     */
    public void setMathScore(int MathScore) {
        this.MathScore = MathScore;
    }

    /**
     * 获取
     * @return EnglishScore
     */
    public int getEnglishScore() {
        return EnglishScore;
    }
    public  int ToltalScore(){
        int ToltalScore=this.getChineseScore()+this.getEnglishScore()+this.getMathScore();
        return ToltalScore;
    }

    /**
     * 设置
     * @param EnglishScore
     */
    public void setEnglishScore(int EnglishScore) {
        this.EnglishScore = EnglishScore;
    }

    public String toString() {
        return "成绩排名从低到高{name = " + name + ",总分"+ToltalScore()+" age = " + age + ", ChineseScore = " + ChineseScore + ", MathScore = " + MathScore + ", EnglishScore = " + EnglishScore + "}";
    }

    @Override
    public int compareTo(sbsb o) {
        //按照总分排 其次语文 数学 英语 年纪 名字首字母
       int sum1=this.getChineseScore()+this.getMathScore()+this.getEnglishScore();
       int sum2=o.getChineseScore()+o.getMathScore()+o.getEnglishScore();
       //比较总分
       int i=sum1-sum2;
       //如果总分一样按语文成绩排序
      i= i==0?this.getChineseScore()-o.getChineseScore():i;
        //如果语文一样按数学成绩排序
        i= i==0?this.getMathScore()-o.getMathScore():i;
        //如果数学一样按英语成绩排序
      i= i==0?this.getEnglishScore()-o.getEnglishScore():i;
        //如果英语一样按年纪排序
      i=i==0?this.getAge()-o.getAge():i;
        //如果年纪一样按名字首字母排序
      i=i==0?this.getName().compareTo(o.getName()):i;
      return i;
    }
}