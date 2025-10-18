package objects;

import java.util.Objects;

public class 知识点2 {
    public static void main(String[] args) {
        //insNull:判断对象是否为null,是的话返回true,反之
        student s1=new student("吉航程",23);
        System.out.println(Objects.isNull(s1));//false
        student s2=null;
        System.out.println(Objects.isNull(s2));//true
        //noNull:判断对象是否为null,和isNull相反
        System.out.println(Objects.nonNull(s1));//true
        System.out.println(Objects.nonNull(s2));//false

    }
}
