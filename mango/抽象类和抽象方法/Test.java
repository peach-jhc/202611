package 抽象类和抽象方法;

public class Test {
    public static void main(String[] args) {
        Frog f = new Frog("喜羊羊",23);
        System.out.println(f.toString());
        f.drink();
        f.eat();
    }
}
