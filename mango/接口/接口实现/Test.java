package 接口.接口实现;

public class Test {
    public static void main(String[] args) {
        Dog d = new Dog("波比",1);
        System.out.println(d.toString());
        d.eat();d.swim();
        Frog f = new Frog("牛蛙",1);
        System.out.println(f.toString());
        f.eat();f.swim();
        Ribbit ribbit=new Ribbit();
        System.out.println(ribbit.toString());
        ribbit.eat();

    }
}
