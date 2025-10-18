package 接口.案例题;

public class Test {
    public static void main(String[] args) {
        BasketballStudent bs = new BasketballStudent("吉航程",23);
        bs.study();
        BasketballCoach bs1=new BasketballCoach("科比",36);
        bs1.teach();
        PingPongStudent pp=new PingPongStudent("吉航程",23);
        pp.study();pp.speak();
        PingPongCoach pp1=new PingPongCoach("马龙",40);
        pp1.teach();pp1.speak();
    }
}
