public class this关键字 {
        //属性
        private int age;
        public void method(){
            int age=23;
            System.out.println(age);//10,触发就近原则
            System.out.println(this.age);//0
            //如果成员变量和局部变量重名 没this就是就近原则

            //定义在方法里面叫局部变量
            //方法外面 类的里面叫成员变量


        }
    }

