package 不可变集合;

public class 知识点95 {
    public static void main(String[] args) {
        /*
         * 细节:
         * 1.如果try中没有遇见问题,代码怎么执行?
         * 2.如果try中遇见多个问题,代码怎么执行?
         * 3.如果try中遇见了问题,没被捕获,代码怎么执行?
         * 4.如果try中遇见问题,那么try下面的代码还会只是么?
         * */


        //1.如果try中没有遇见问题,代码怎么执行?
        //会把try里面所有的代码执行完毕,但是不的执行catch里面的代码
        //然后执行体系外的代码
        //注意:catch里面的代码只有当抓住异常才执行
        int[] arr = {1};

        try {
            //可能出现异常的代码
            System.out.println(arr[0]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("索引越界了!!!!!!!!!");
        }


        System.out.println("看看我执行了吗?");


    }
}
