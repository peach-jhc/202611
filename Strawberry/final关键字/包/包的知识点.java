package final关键字.包;

public class 包的知识点 {
    //包:就是文件夹,管理不同功能的java文件,方便后期代码维护
    //包的命名规则:公司域名反写+包的租用(全小写,见名知意)
    //例如:www.heima.com  在包下面创建一个学生类:com.heima.domain.student

    //使用类的其他规则:
    //其实你要调用一个类的时候 比如 student S=new student();
    //其实他原始的写法是com.heima.domain.student S=new com.heima.domain.student();
    //import关键字 import com.heima.domain.student
    //导包后就直接是student S=new student(); 表示student类是import com.heima.domain.student下的student类

    //注意:
    //1.使用同一个包的类时 不需要导包
    //2.使用java.lang包中的类不需要导包 比如字符串
    //3.其他情况都需要导包
    //4.如果同时使用两个包中的同类名字,需要用全类名
}
