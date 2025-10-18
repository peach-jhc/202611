package 集合练习题;

import java.util.ArrayList;
import java.util.Scanner;

public class 学生管理系统 {
static ArrayList<students>list = new ArrayList<>();
static {
    list.add(new students("123","123",23,"sichuan"));
}
    public static void main(String[] args) {
        //需求:采取控制台的方式去书写学生管理系统
        //"----------欢迎来到黑马学生管理系统-----------"
        //"1"添加学生
        //"2"删除学生
        //"3"修改学生
        //"4"查询学生
        //"5"退出
        //"请输入您的选择"

        //学生属性 id  年纪 姓名 住址
        //添加功能:键盘录入每一个学生信息 满足以下要求:id唯一
        //删除功能:键盘录入学生的id 满足以下要求:id存在删除 id不存在提示不存在
        //修改功能:键盘录入要修改的学生id  :id存在 继续录入其他信息 id不存在提示没 且返回菜单
        //查询功能:打印所有学生的信息: 如果没有学生信息提示无学生信息 请添加在查询
        //如果有学生信息 需要按照以下格式输出:
        //id   姓名   年纪  家庭住址
        //xx   xx     xx    xx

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
