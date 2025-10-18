public class this的内存图 {
    public static void main(String[] args) {
        this关键字 gf=new this关键字();

        gf.method();

        /*
        public void method(){
            int age=23;
            System.out.println(age);//10,触发就近原则
            System.out.println(this.age);//this的本质就是方法调用者的地址值
            //我要获取001里的age 就是0
            */


    }
}
