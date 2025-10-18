package 文字格斗游戏练习题;

import java.util.Random;

public class Role {
    //测试题文字版格斗游戏
    //每个游戏的姓名 血量 都不一样
    //在选择人物的时候(new对象的时候),这些都确定下来的
    //一人打一哈,谁还有🩸谁赢
    private String name;
    private int blood;
    private char gender;
    private String face;//长相随机的
    String[]boyface={"风流倜傥","气宇轩昂","貌若潘安","奇丑无比","五官端正"};
    String[]girlface={"沉鱼落雁","闭月羞花","倾国倾城","瑜伽裤姐","黑丝姐哈哈"};

    //攻击描述
    String[]attack_desc={
            "%s使用闪电五连鞭,闪身到对方身后,一定子向%s脑壳上闷起",
            "%s使出一招猴子摘桃,飞身跳跃往%s下盘攻去"
            ,"%s大声呵斥,使用了传说中的音波功,向%s发起了伶俐的攻势"

    };
    String[]injureds_desc={
            "结果%s后退半步,毫发无损",
            "结果给%s造成一处瘀伤"
            ,"%s摇摇欲坠,狠狠摔在地上"
            ,"结果%s一声惨叫,口中鲜血直冒,像软泥一样塌陷了下克"
    };

    public Role() {
    }

    public Role(String name, int blood,char gender) {
        this.name = name;
        this.blood = blood;
        this.gender = gender;
        //随机长相
        setFace(gender);
    }


    public char getGender() {
        return gender;
    }

    public void setGender(char gender) {
        this.gender = gender;
    }

    public String getFace() {
        return face;
    }

    public void setFace(char gender) {
        //长相是随机的,且根据男女不同随机数组不同
        Random rand = new Random();
        if(gender=='男'){
            int x=rand.nextInt(boyface.length);
            face=boyface[x];
        }else if(gender=='女'){
            int x=rand.nextInt(girlface.length);
            face=girlface[x];


        }else{
            this.face="不男不女";
        }
        this.face = face;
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
        this.name = name;
    }

    /**
     * 获取
     * @return blood
     */
    public int getBlood() {
        return blood;
    }

    /**
     * 设置
     * @param blood
     */
    public void setBlood(int blood) {
        this.blood = blood;
    }


    //定义一个方法攻击别人
    //思考 谁攻击谁?
    // 文字格斗游戏练习题.Role r1=new 文字格斗游戏练习题.Role();
    //文字格斗游戏练习题.Role r2=new 文字格斗游戏练习题.Role();
    //r1.攻击(r2);
    //方法的调用者去攻击参数
    public void attack(Role role){
        //输出一个攻击的效果
        Random rand = new Random();
        int x=rand.nextInt(attack_desc.length);
        String KunFu=attack_desc[x];
        System.out.printf(KunFu,this.getName(),role.getName());
        System.out.println();
        //计算造成伤害 随机的 范围1~20血

        int hurt=rand.nextInt(20)+1;//攻击伤害

        int remainblood=role.getBlood()-hurt;//剩余血量
        remainblood=remainblood<0?0:remainblood;//对剩余血量做验证 如果为负数就为0
        //修改挨揍人的血量
        role.setBlood(remainblood);

        //受伤的描述
        //血量>90 用0索引描述
        //70-90 1索引
        //50-70 2索引
        //1-20 3索引
        if(remainblood>=80){
            System.out.printf(injureds_desc[0],role.getName());
        }else if(remainblood>=60){
            System.out.printf(injureds_desc[1],role.getName());
        }else if(remainblood>=40){System.out.printf(injureds_desc[2],role.getName());}
        else if(remainblood<40){System.out.printf(injureds_desc[3],role.getName());}
        System.out.println();

        //this表示方法的调用者

    }
    public void showRoleInfo(){
        System.out.println("姓名为"+getName());
        System.out.println("血量为"+getBlood());
        System.out.println("性别为"+getGender());
        System.out.println("长相为"+getFace());
    }

}
