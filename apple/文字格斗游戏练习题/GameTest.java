package 文字格斗游戏练习题;

public class GameTest {
    public static void main(String[] args) {
        //1.创建第两个角色
        Role r1 = new Role("乔峰",99,'男');
        Role r2 = new Role("梅超风",77,'女');
        //展示一下角色信息
        r1.showRoleInfo();
        r2.showRoleInfo();
        //2.开始决斗 回合制
        while(true) {
            r1.attack(r2);//乔峰打鸠摩智
            if(r2.getBlood()==0){
                System.out.println(r1.getName()+"KO了"+r2.getName());
                break;
            }
            r2.attack(r1);
            if(r1.getBlood()==0){
                System.out.println(r2.getName()+"KO了"+r1.getName());
                break;
            }

        }
    }
}
