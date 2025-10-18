package 接口.接口多学三招.第一招;

public class 知识点 {
    public static void main(String[] args) {
        //JDK8 JDK9可以在接口里面写方法,需要用default修饰
        //格式:public default 返回值类型 方法名(参数列表){方法}
        //注意:不是抽象方法,不强制重写,重写的时候要去掉default关键字
        //注意:学方法的时候public可以省略 default不可以
        //注意:如果多个接口存在相同名字的默认方法 子类就必须重写方法
    }
}
