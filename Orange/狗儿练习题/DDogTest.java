package 狗儿练习题;

public class DDogTest {
    public static void main(String[] args) {

        HHusky h=new HHusky();
        h.eat();h.BreakHome();
        h.LookHome();h.drink();
        System.out.println("=================================");
        SharPei s=new SharPei();
        s.eat();s.drink();
        s.LookHome();
        System.out.println("=================================");
        ChineseDog c=new ChineseDog();
        c.eat();c.drink();
        c.LookHome();
    }
    }

