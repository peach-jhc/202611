public class GirlFriend {
    //写女朋友类,创建女朋友类对象
    //给女朋友的属性赋值且调用女朋友类方法


    //属性
    private String name;
    public void setName(String name) {
        //局部变量表示测试类中调用方法传递过来的数据
        //等号的左边表示成员位置的name
        this.name = name;
    }
    public String getName() {
        return name;
    }
    //set(赋值)


    //针对于每个私有化的成员变量,都要提供set和get方法
    //set方法:给成员赋值
    //get方法:对外提供成员变量的值
    //private保证了数据安全 因为private只能在本类访问
    //用了private让外面不能直接调用 如果还要赋值 只能用set方法
    //set可以过滤非法数据 等set通过了要获取用get方法
    //setxxx()和getxxx()都用public修饰
    //然后就是返回值类型多注意!

    private int age;
    public GirlFriend(){
        System.out.println("这就是虚拟机帮我生成的构造方法");
    }
    public GirlFriend(String name,int age,String gender){
        this.name = name;
        this.age = age;
        this.gender = gender;
    }
    public void setAge(int a){
        if(a>=18&&a<=24){age=a;}
        else {
            System.out.println("年纪不合适啊...");
        }
    }
    //get(获取)
    public int getAge(){
        return age;
    }

    private String gender;
    public void setGender(String gender){
        this.gender = gender;
    }
    public String getGender(){
        return gender;
    }
    //行为
    public void sleep() {
        System.out.println("女朋友在睡觉.....");
    }
    public void eat() {
        System.out.println("女朋友在吃饭.....");
    }
}
