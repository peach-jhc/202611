package 不可变集合;

import java.util.Scanner;

public class 知识点105 {
    public static void main(String[] args) {
        /*
        * 需求:键盘录入自己心意女友姓名和年纪
        * 姓名长度:3~10个字
        * 年纪范围:18~40
        * 超出这个范围的异常数据不能正常赋值,需要重新录入,直到录到正确为止
        * 提示:需要考虑到所有情况,比如录入年纪超出范围,录入年纪录入abc字符等等情况
        * */

        girf g = new girf();
        Scanner sc = new Scanner(System.in);
        while (true) {
            try {
                System.out.println("请输入你女友的名字");
                String name = sc.nextLine();
                g.setName(name);
                System.out.println("请输入你女友的年纪");
                int age = Integer.parseInt(sc.nextLine());
                g.setAge(age);
                break;//如果所有都正确,才跳出
            } catch (NumberFormatException e) {
                System.out.println("数字格式化异常,请确保您输入的是数字");
            }catch (NameFormatException e) {
              e.printStackTrace();
            }catch (AgeException e) {
               e.printStackTrace();
            }
        }
        System.out.println(g);



    }
}
class girf{
    private String name;
    private int age;

    public girf() {
    }

    public girf(String name, int age) {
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
        int length = name.length();
        if (length > 5) {
            throw new NameFormatException("请确保您输入的名字小于五个字符");
        }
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
        if (age <=18 ||age>=40) {
            throw new AgeException("请确保您输入的年纪在18-40之间");
        }
        this.age = age;
    }

    public String toString() {
        return "girf{name = " + name + ", age = " + age + "}";
    }
}

//自定义异常:自己写异常的问题
/*
 * 1.定义异常类 (见名知意)
 * 2.写继承关系(运行时 or 编译时)
 * 3.空参构造
 * 4.代参构造
 * */


//NameFormat:当前异常的名字,表示姓名格式化问题
//Exception:表示当前类是一个异常类 , 后缀

//运行时:RuntimeException 核心:由于参数问题导致运行问题
//编译时:Exception 核心:提醒程序员检查代码
class NameFormatException extends RuntimeException {
    public NameFormatException() {
    }

    public NameFormatException(String message) {
        super(message);
    }
}
class AgeException extends RuntimeException {
    public AgeException(String message) {
        super(message);
    }

    public AgeException() {
    }
}