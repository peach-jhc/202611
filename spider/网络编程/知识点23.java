package 网络编程;

import javax.xml.transform.Source;
import java.util.UUID;

public class 知识点23 {
    public static void main(String[] args) {
        //上个作业 如果我要多拷贝几次 我服务端的名字重复了就把上次上传的东西覆盖了怎么了?
        //名字唯一就行 有个类UUID
        UUID uuid = UUID.randomUUID();
        System.out.println(uuid);
        //不想要横杠用长度为0的字符串给他替代了
        System.out.println(uuid.toString().replace("-",""));
    }
}
