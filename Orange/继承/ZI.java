package 继承;

public class ZI extends Fu{
    String name="zi";
    public void zishow() {
        String name="zishwo";
        System.out.println(name);//局部位置找
        System.out.println(this.name);//本类成员位置找
        System.out.println(super.name);//父类位置找,都找不到就逐级向上,找不到代码报错就
    }

    //测试
    //成员变量的访问特点:
    //1.就近原则:先找儿子再找爹 儿子没得用爹的 找不到祖宗还没得就报错
    //2.this.name是方法这个name super.name是爹的name
    public static void main(String[] args) {
        ZI zi = new ZI();
        zi.zishow();
    }
}
