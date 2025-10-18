package 动态代理;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

public class 知识点1 {
    public static void main(String[] args) {
        /*不懂去199看*/
        //什么是动态代理?
        //无浸入式的给代码增加额外的功能

        //1.获取代理对象
        bigstar A = new bigstar("吉航程");
        star porxy = proxyUtil.createPORXY(A);
        //2.调用唱歌的方法
        String 武家坡 = porxy.rap("武家坡");
        System.out.println(武家坡);


    }
}
class bigstar implements star{
    String name;

    public bigstar() {
    }

    public bigstar(String name) {
        this.name = name;
    }

    public String rap(){
        System.out.println(this.name+"在唱歌哈哈哈");
    return "thanksbro!";}

    /**
     * 获取
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * 设置
     * @param name
     */
    public void setName(String name) {
        this.name = name;
    }

    public String toString() {
        return "bigstar{name = " + name + "}";
    }

    @Override
    public String rap(String s) {
        System.out.println(this.name+"在唱歌哈哈哈");
        return "thanksbro!";
    }
}
class proxyUtil{
    /*方法的作用:
            给一个明星对象,创建一个代理
    * 形参:被代理的明星对象
         返回值:被代理的明星对象

         外面的人想让我唱歌是怎么样的
         1.获取代理对象
         代理对象=ProxyUtil.createProxy(大明星的对象)
         2.再调用代理的唱歌方法
         代理对象.唱歌方法();
    * */
    public static star createPORXY(bigstar bigstar){
        //用newProxyInstance方法去创建代理对象
        //参数1:用于指定那个类加载器,去加在生成的代理类
        //参数2:指定接口,这些接口用于指定生成代理什么,也就是那些方法
        //参数3:用来指定生成的代理对象要干什么事情
        star s= (star) Proxy.newProxyInstance(
                proxyUtil.class.getClassLoader(),
                new Class[]{star.class},
                new InvocationHandler() {

                    @Override
                    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
                        //参数1:代理的对象
                        //参数2:要运行的方法(rap)
                        //参数3:调用rap方法传递的实参
                        if(method.getName().equals("rap")){
                            System.out.println("准备话筒!收钱! 把钱给吉航程!");
                        }
                       return method.invoke(bigstar,args);
                    }
                }



        );
        return s;
    }
}