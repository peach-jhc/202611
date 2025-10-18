package 正则表达式;

public class 知识点1 {
    public static void main(String[] args) {
        //正则表达式:一种规则,可以校验字符串是否满足一定的规则

        //如果验证qq好是不是对的
        //qq号的规则是:长度[6,20] 0不能开头 全是数字
        //以前的方式
        String qq="1329643709";
        boolean b = CheckQQ(qq);
        System.out.println(b);
        //正则表达式方式
        //qq.matches("正则表达式");
        boolean matches = qq.matches("[1-9]\\d{5,19}");//真香
        System.out.println(matches);
        //判断身份证 用户名 手机号 密码是否满足规则.....................
    }
   //定义一个检验qq号的方法
    public static boolean CheckQQ(String qq){
        //核心思想:先判断异常数据 逆向思维的
        //长度[6,20]
        int length = qq.length();
        if(length<6||length>20){return false;}
        //0不能开头
        char c = qq.charAt(0);
        if(c=='0'){return false;}
        //全是数字
        for (int i = 0; i < qq.length(); i++) {
            char c1 = qq.charAt(i);
            if(c1<0||c1>'9'){return false;}

            }return true;
        }

    }

