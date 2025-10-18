package 集合练习题;

import 学生信息练习题.Student;

import javax.xml.transform.Source;
import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class 学神管理系统升级版带着写 {
    public static void main(String[] args) {
        //要求:为学生管理系统书写一个登录 注册 忘记密码的功能
        //只有用户登陆成功之后才能进到学生管理系统警醒增删改查
        //登陆界面
        /*
        sout("欢迎来到学生管理系统")
        sout("请选择操作 1.登陆 2.注册 3.忘记密码")
        */
        //用户类 密码 身份证号码 手机号码
        /*注册功能需要满足:
        验证用户名唯一
        长度在3~15之间
        只能是字母和数字的组合可不可以纯数字
        密码键盘录入两次一样的才可以注册2
        
        身份证号码长度18 不可以0开头 前17只能是数字 最后一位可以数字可以x或X
         */
  /*登录功能
  1.键盘录入用户名
  2.键盘录入密码
  3.键盘录入验证码
  验证码要求:用户如果未注册 直接结束方法
  且提示:用户名未注册 请先注册
  判断验证码是否正确  如果不正确 重新输入
  在判断用户名和密码是否正确 有3次机会
  验证码规则:长度5 由4为大写或者小写字母组成可以重复
  和1位数字组成 且数字可以在任何位置
   */
 /*修改密码
 1.键盘录入用户名 判断用户名是否存在 如果不存在
 直接姐夫方法 且提示:未注册
 2.键盘录入身份证和手机号
 3.判断当前的手机号和身份证是否一致
 如果一直,则提示输入新密码进行修改
 如果不一致 则提示:账号信息不匹配 修改失败
  */
        ArrayList<users> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("欢迎来到学生管理系统");
            System.out.println("请选择操作:1.登录 2.注册 3.修改密码");
            String choose = sc.nextLine();
            switch (choose) {
                case "1" -> login(list);
                case "2" -> register(list);
                case "3" -> forgetPassword(list);
                case "4" -> System.out.println("退出");
                default -> System.out.println("没有这个选项");
            }
        }

    }

    private static void forgetPassword(ArrayList<users> list) {
        Scanner sc = new Scanner(System.in);
        System.out.println("输入用户名");
        String username = sc.nextLine();
        boolean contains = contains(list, username);
        if(!contains){
            System.out.println("当前输入的用户名未注册");return;
        }
        System.out.println("请输入身份证号码");
        String id = sc.nextLine();
        System.out.println("请输入手机号码");
        String phonenumber = sc.nextLine();
        //users user=new users(null,null,id,phonenumber);
          int index=findIndex(list,username); //通过用户名获的用户对象索引
          users user = list.get(index);
          if(!(user.getPhonenumber().equals(phonenumber)&&user.getNumber().equals(id))){
              System.out.println("身份证号码或手机号有误, 你不能修改密码");return;
          }//代码执行到这里 表示所有数据验证成功
        String password;
        String password2;
        while (true) {
            System.out.println("请输入新密码");
            password = sc.nextLine();
            System.out.println("请确认新密码");
             password2 = sc.nextLine();
            if(password.equals(password2)){
                System.out.println("两次密码输入一致");break;
            }else{
                System.out.println("两次密码输入不一致,请重输入");continue;
            }
        }
        user.setPassword(password);
        System.out.println("修改成功");

    }

    private static int findIndex(ArrayList<users> list, String username) {
        for (int i = 0; i < list.size(); i++) {
            if (username.equals(list.get(i).getUsername())) {
                return i;
            }
        }return -1;
    }



    private static void register(ArrayList<users> list) {
        System.out.println("注册");
        //用户名 密码 身份证号码 手机号码放进去
        //再把对象放入集合里
        Scanner sc = new Scanner(System.in);
        String username;
        while (true) {
            System.out.println("请输入用户名");
             username = sc.nextLine();
            boolean flag1 = checkUserName(username);
            if (!flag1) {
                System.out.println("用户名格式不满足条件需要重新输入")
                ;
                continue;

            }
            boolean flag2 = contains(list, username);
            if (flag2) {
                System.out.println("用户名" + username + "已存在");
            } else {
                System.out.println("用户名" + username + "可用");
                break;

            }
            //检查用户名是否唯一

        }
        //键盘录入密码
        //两次输入的一致
        Scanner sc1 = new Scanner(System.in);
        String password;
        while (true) {
            System.out.println("请录入你的密码");
            password = sc1.nextLine();
            System.out.println("请确认你录入的密码");
            String password1 = sc1.nextLine();
            if (!password.equals(password1)) {
                System.out.println("两次密码不一致请重录入");
                continue;
            } else {
                System.out.println("两次密码一致,继续录入其他信息");
                break;
            }
        }
        ////键盘录入身份证号码
        //长度18 不能0开头 前17位必须是数字 最后可以是数字或者Xx
        String id;
        while (true) {
            System.out.println("请录入身份证的号码");
            id = sc.nextLine();
            boolean flag3 = checkId(id);
            if (flag3) {
                System.out.println("身份证号码满足要求");
                break;
            } else {
                System.out.println("身份证格式有误,请从输入");
            }
        }
        //键盘录入手机号码
        //长度11位 不能0开头 只能是数字
        String PhoneNumber;
        while (true) {
            System.out.println("请录入手机号码");
            PhoneNumber = sc.nextLine();
            Boolean flag4 = checkPhoneNumber(PhoneNumber);
            if (flag4) {
                System.out.println("你录入的手机号可以使用");
                break;
            }else{
                System.out.println("请按要求录入正确的手机号");
            }
        }
        //把数据添加在用户对象中再把对象添加在集合里
        users user1 = new users(username, password, id, PhoneNumber);
        list.add(user1);
        System.out.println("注册成功");
        //遍历集合验证是否成功
        Printlist(list);


    }

    private static void Printlist(ArrayList<users> list) {
        for (int i = 0; i < list.size(); i++) {
           ;
            System.out.println(
                    "用户名为"+list.get(i).getUsername()+"身份证为"+ list.get(i).getNumber()
                    +"密码为"+list.get(i).getPassword()+ "电话为"+list.get(i).getPhonenumber()
                    );
        }
    }

    private static Boolean checkPhoneNumber(String phoneNumber) {
    //键盘录入手机号码
    //长度11位
    if (!( phoneNumber.length()==11)){return false;}
    //不能0开头
   if( phoneNumber.startsWith("0") ){return false;}
   //只能是纯数字
        for (int i = 0; i < phoneNumber.length(); i++) {
            char c = phoneNumber.charAt(i);
            if(!(c>='0'&&c<='9')){return false;}
        }return true;
    }

    private static boolean checkId(String id) {
        //长度18位
        if (!(id.length() == 18)) {
            return false;
        }
        //不能以0开头
        if (id.startsWith("0")) {
            return false;
        }
        //前17位必须是数字
        for (int i = 0; i < id.length() - 1; i++) {
            char c = id.charAt(i);
            if (!(c >= '0' && c <= '9')) {
                return false;
            }
        }
        //最后一位
        if (!((id.charAt(17) >= '0' && id.charAt(17) <= '9') || (id.charAt(17) == 'x') || (id.charAt(17) == 'X'))) {
            return false;
        }

        return true;
    }

    private static boolean contains(ArrayList<users> list, String username) {
        //循环遍历集合得到每一个用户对象
        //拿着用户对象的用户名和username比较
        for (int i = 0; i < list.size(); i++) {
            boolean equals = username.equals(list.get(i).getUsername());
            if (equals) {
                return true;
            }
        }
        return false;
    }

    private static boolean checkUserName(String username) {
        // 长度在3~15之间
        if (username.length() < 3 || username.length() > 15) {
            return false;
        }//到这里长度符合要求
        // 只能是字母和数字的组合
        //循环得到username的每个字符,有一个不是字母和数字返回false
        for (int i = 0; i < username.length(); i++) {
            char c = username.charAt(i);
            if (!((c >= '0' && c <= '9') || (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z'))) {
                return false;
            }
        }//循环走到这里  用户名满足长度且说明字符都是字母或者数字

        //可是不可以纯数字
        //统计在username里有好多个字母 如果说大于0说明有字母就符合
        int count = 0;
        for (int i = 0; i < username.length(); i++) {
            char c = username.charAt(i);
            if (((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z'))) {
                count = count + 1;
                break;
            }
        }
        return count > 0;
    }

    private static void login(ArrayList<users> list) {
     Scanner SC = new Scanner(System.in);
        for (int i = 0; i < 3; i++) {
            System.out.println("请先输入你注册的用户名");
            String username = SC.nextLine();
            boolean falg5 = contains(list,username);
            if (!(falg5)) {
                System.out.println("用户名未注册,请你先注册");
                return;
            }
            System.out.println("请输入密码");
            String password = SC.nextLine();

            while (true) {
                String getcode = getcode();
                System.out.println("当前验证码为"+getcode);
                System.out.println("请输入验证码");
                String code=SC.nextLine();
                boolean equals = code.equalsIgnoreCase(getcode);
                if(equals){
                    System.out.println("验证成功!");break;
                }else{
                    System.out.println("验证码错误,重新输入");
                }
        }
            //验证用户名和密码
            //集合中是否包含用户名和密码
            //定义一个方法:验证用户名和密码是否正确的
            //封装思想:把零散的数据封装成一个对象 需要数据传递整体就ok了的
            users user1 = new users(username, password,null,null);
            boolean flag6=checkusernameinfo(list,user1);
            if(flag6){
                System.out.println("登录成功,可以使用学生管理系统");
                students ss=new students();
                startSstudentSystem();
                break;
            }
            else{
                System.out.println("登录失败,用户名或密码有误");
                if(i==2){

                    System.out.println("当前账号"+user1.getUsername()+"被锁定,请联系吉航程");
                return;}else{
                    System.out.println("用户名或密码错误还剩"+(2-i)+"次机会");
                }
            }
            //
        }




    }

    private static boolean checkusernameinfo(ArrayList<users> list,users user1) {
        //判断是否存在用户名和密码 存在登录成功
        //不存在登录失败
        for (int i = 0; i < list.size(); i++) {
          if (list.get(i).getUsername().equals(user1.getUsername())&&list.get(i).getPassword().equals(user1.getPassword())) {
              return true;
          }

        }return       false;
    }


    public static String getcode(){
        //创建一个集合 添加所有大小写字母
        ArrayList<Character>list=new ArrayList<>();
        for (int i = 0; i < 26; i++) {
            list.add((char)('a'+i));
            list.add((char)('A'+i));
        }
        Random r=new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 4; i++) {
           int index = r.nextInt(list.size());
            Character c = list.get(index);
            sb.append(c);
        }
        int anInt = r.nextInt(10);
        char[] charArray = sb.append(anInt).toString().toCharArray();
        for (int i = 0; i < charArray.length; i++) {
            int anInt1 = r.nextInt(charArray.length);
            char x
            =charArray[i];
            charArray[i] = charArray[anInt1];
            charArray[anInt1] = x;
        }String yzm=new String(charArray);
        return  yzm;
    }
    public static  void startSstudentSystem(){
        ArrayList<students>list = new ArrayList<>();
        loop:while (true) {
            System.out.println("===========================================");
            System.out.println("欢迎来到黑马程序员学生管理系统");
            System.out.println("1添加学生");
            System.out.println("2删除学生");
            System.out.println("3修改学生");
            System.out.println("4查询学生");
            System.out.println("5退出");
            System.out.println("请输入您的选择");
            Scanner sc = new Scanner(System.in);
            String chooce = sc.next();
            switch (chooce) {
                case "1"-> add(list);
                case "2"-> del(list);
                case "3"-> upd(list);
                case "4"-> find(list);
                case "5"-> {
                    System.out.println("5退出");
                    //break loop;
                    System.exit(0);}//停止虚拟机运行
                default -> System.out.println("没这个选项");


            }

        }

    }
    //添加学生方法
    public static void add(ArrayList<students>list) {
        students stu=new students();
        Scanner sc = new Scanner(System.in);

        String id = null;
        while (true) {
            System.out.println("录入学生id");
            id = sc.next();
            boolean flag = check(list, id);
            if(flag){
                System.out.println("当前id已存在,请重新输入");
            }else{stu.setId(id);break;}
        }


        System.out.println("录入学生姓名");
        String name = sc.next();
        stu.setName(name);

        System.out.println("录入学生年纪");
        int age = sc.nextInt();
        stu.setAge(age);

        System.out.println("录入学生的家乡在哪");
        String home = sc.next();
        stu.setHome(home);

        list.add(stu);
        System.out.println("添加成功");





    }
    //删除学生
    public static void del(ArrayList<students>list) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入删除学生id");
        String id = sc.nextLine();
        int delete = delete(list, id);
        if(delete >=0){System.out.println("id为"+list.get(delete).getId()+"的学生删除成功");
            list.remove(delete);
        }
        else{
            System.out.println("不存在这个学生,没法删除");
        }

    }
    //修改学生
    public static void upd(ArrayList<students>list) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请录入要修改学生的id");
        String id = sc.nextLine();
        int delete = delete(list,id);
        if(delete >=0){
            System.out.println("请输入要修改的学生的姓名");
            String newname=sc.nextLine();
            list.get(delete).setName(newname);
            System.out.println("请输入要修改的学生的年纪");
            int newage=sc.nextInt();
            list.get(delete).setAge(newage);
            System.out.println("请输入要修改的学生的家庭住址");
            String newhome=sc.next();
            list.get(delete).setHome(newhome);
            System.out.println("学生信息修改成功修改成功");
            return;
        }else{
            System.out.println("要修改的学生不存在");return;
        }

    }
    //查询学生
    public static void find( ArrayList<students>list) {
        if(list.size()==0){
            System.out.println("当前没学生信息,请添加在操作");return;
        }
        System.out.println("id\t姓名\t年纪\t家庭住址");//打印表头
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i).getId()+"\t"+list.get(i).getName()+"\t"+list.get(i).getAge()+"\t"+list.get(i).getHome());
        }

    }
    //判断id在集合中的唯一性
    public static boolean check(ArrayList<students>list,String id){
        for (int i = 0; i < list.size(); i++) {
            if(list.get(i).getId().equals(id)){
                return true;
            }
        }return false;
    }
    //通过索引删除学生的信息
    public static int delete(ArrayList<students>list,String id) {
        for (int i = 0; i < list.size(); i++) {
            if(list.get(i).getId().equals(id)){
                return i;
            }
        }return -1;

    }

}
