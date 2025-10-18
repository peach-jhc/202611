package IO流;

import com.sun.jdi.Value;

import java.util.Map;
import java.util.Properties;
import java.util.Set;

public class 知识点81 {
    public static void main(String[] args) {
        //配置文件
        /*好处:1.可以把软件的设置永久化存储
              2.如果我们要修改参数,不需要改动代码,直接修改配置文件就可以了

              properties配置文件:properties是一个双列集合,拥有Map集合所有特点
              特点1:键值对存储
              特点2:后缀名为properties
              特点3:properties对象没有泛型 可以添加任意类型数据(一般只添加字符串类型数据)


         */

        //1.创建集合对象
        Properties ps = new Properties();
        //2.添加数据
        ps.put("aaa","bbb");
        ps.put("aaaa","bbb");
        ps.put("aaaaa","bbb");
        ps.put("aaaaaa","bbb");
        System.out.println(ps);
        System.out.println( "================");
        //3.遍历集合(键找值)
        Set<Object> keySet = ps.keySet();
        for (Object key : keySet) {
            Object Value = ps.get(key);//值
            System.out.println(key+"="+ Value);
        }
        System.out.println( "================");
        //4.遍历集合(键值对)
        Set<Map.Entry<Object, Object>> entries = ps.entrySet();
        for (Map.Entry<Object, Object> entry : entries) {
            Object key = entry.getKey();
            Object Value = entry.getValue();
            System.out.println(key+"="+ Value);
        }
    }
}
