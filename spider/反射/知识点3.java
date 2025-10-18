package 反射;

import java.lang.reflect.Field;

public class 知识点3 {
    public static void main(String[] args) throws ClassNotFoundException, NoSuchFieldException, IllegalAccessException {
        System.out.println("==============");
        //Field类:成员变量的对象
        //getFields():返回所有公共成员变量对象的数组
        //getDeclaredFields():所有成员变量包括私有
        //getField():获取单个的公共成员变量
        //getDeclaredField():获取单个成员变量对象

        //1.获取class字节码文件的对象
        Class<?> bClass = Class.forName("反射.wangfan");
        //2.获取所有公共成员变量
        Field[] fs1 = bClass.getFields();
        for (Field f : fs1) {
            System.out.println(f);
        }

        System.out.println("================");
        //获取所有的包括私有的
        Field[] fs2 = bClass.getDeclaredFields();
        for (Field f : fs2) {
            System.out.println(f);
        }
        System.out.println("===============");
        //获取单个的成员变量
        Field gender = bClass.getField("GENDER");
        System.out.println(gender);
        //可以通过gender获取权限修饰符
        int modifiers = gender.getModifiers();
        System.out.println(modifiers);//公共的
        //还可以获取成员变量名
        String name = gender.getName();
        System.out.println(name);//GENDER
        //还可以获取数据类型
        Class<?> type = gender.getType();
        System.out.println(type);
        //还可以获取成员变量记录的值 前提是要有个对象
        wangfan wangfan = new wangfan("王凡",23,"骚货");
        Object o = gender.get(wangfan);
        System.out.println(o);
        //可以修改对象记录的值
        gender.set(wangfan,"肉便器");
        System.out.println(wangfan);

    }
}
class wangfan{
    private String NAME;
    private int AGE;
    public String GENDER;

    public wangfan() {
    }

    public wangfan(String NAME, int AGE, String GENDER) {
        this.NAME = NAME;
        this.AGE = AGE;
        this.GENDER = GENDER;
    }

    /**
     * 获取
     * @return NAME
     */
    public String getNAME() {
        return NAME;
    }

    /**
     * 设置
     * @param NAME
     */
    public void setNAME(String NAME) {
        this.NAME = NAME;
    }

    /**
     * 获取
     * @return AGE
     */
    public int getAGE() {
        return AGE;
    }

    /**
     * 设置
     * @param AGE
     */
    public void setAGE(int AGE) {
        this.AGE = AGE;
    }

    /**
     * 获取
     * @return GENDER
     */
    public String getGENDER() {
        return GENDER;
    }

    /**
     * 设置
     * @param GENDER
     */
    public void setGENDER(String GENDER) {
        this.GENDER = GENDER;
    }

    public String toString() {
        return "wangfan{NAME = " + NAME + ", AGE = " + AGE + ", GENDER = " + GENDER + "}";
    }
}
