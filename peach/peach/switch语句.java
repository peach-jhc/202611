public class switch语句 {
    public static void main(String[] args) {
        /*格式switch(表达式){case 值1: 语句1;break;case 值2 语句2;break;......
        default: 语句n+1;break;}*/
        //运行流程:表达式只能是个值 再和case后面的值做比较 遇到break跳出结束整个switch
        //如果都不匹配 执行default里面的语句
        //cese后面只能是字面量不是能变量 case的值不能重复的


        //案例:我想吃面,我妈会做重庆小面 刀削面 鸡蛋面 兰州拉面
        //如果我想的我妈会做我就得吃 不然只能吃泡面

        //分析:1.定义我想吃的面
        //2.用switch跟我妈会做的面做匹配
        String noodles="重庆小面";
        switch(noodles){
            case"重庆小面":
                System.out.println("幺儿吃重庆小面");
                break;
            case"兰州拉面":
                    System.out.println("幺儿吃兰州拉面");
                    break;
            case"刀削面":
                System.out.println("幺儿吃刀削面");
                break;
            case"鸡蛋面":
                System.out.println("幺儿吃鸡蛋面");
                break;
            default:
                System.out.println("吃泡面");
                break;

        }



    }
}
