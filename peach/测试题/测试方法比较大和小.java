package 测试题;

public class 测试方法比较大和小 {
    public static void main(String[] args) {
        //需求:先定义方法,比较两个长方形的面积
        //我要干嘛?求长方形面积比较
        //需要什么 长和宽
        //结果如果要用必须写返回值
        //不用就不写返回值了

        //调用方法获取长方形的面积
        double result1=method(13.5,14.9);
        double result2=method(78,1.9);
        if(result1<result2){
            System.out.println("第一个长方形面积更大");
        }
        else{
            System.out.println("第二个长方形面积大");
        }
    }
    //直接写一个方法专门求长方形面积
    public static double method(double a, double b) {
       double result = a *b;
        return result;
    }
}
