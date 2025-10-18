import java.util.Scanner;

public class ifelseifelse的语句 {
    //格式:if(关系表达式){表达式}else if(){}elseif(){}........else{};
    //必须执行一个 执行一个就完成 如果都不满足执行备胎else else可以不写
    
    /*案例:小明考试95-100分 给5000
     90-94给4500
     85-89给4000
     80-84给3000
     60-80给1000
     没及格打屁股
     */
    //分析
    // 1.键盘录入小明的成绩
    //2.用ifelseelse写出对应的奖惩
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("宝贝儿子你这次考了好多分呀?");
        int score = sc.nextInt();
        //满分0-100才合理
        if (score >=0&&score <=100) {if(score>=95 && score<=100){
            System.out.println("爸爸奖励你5000");
        }else if(score>=90 && score<=94){
            System.out.println("爸爸奖励你4500");
        }else if(score>=85 && score<=89){
            System.out.println("爸爸奖励你4000");
        }else if  (score>=80 && score<=84){
            System.out.println("爸爸奖励你3000");
        }else if  (score>=60 && score<=80){
            System.out.println("爸爸奖励你1000");
        }else {
            System.out.println("爸爸要打你屁股");
        }}
        else{
            System.out.println("胡说八道爸爸要打死你哟");
        }
    }
}
