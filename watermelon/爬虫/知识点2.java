package 爬虫;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class 知识点2 {
    public static void main(String[] args) throws Exception {
        /*
         * 需求把链接:https://www.bing.com/search?q=%E8%BA%AB%E4%BB%BD%E8%AF%81%E5%A4%A7%E5%85%A8&form=ANSPH1&refig=6715f89b936347ebbd2983bcf056ea94&pc=U531
         * 上的身份证全部爬取出来
         */

        // 创建一个URL对象
        URL url = new URL("https://www.bing.com/search?q=%E8%BA%AB%E4%BB%BD%E8%AF%81%E5%A4%A7%E5%85%A8&form=ANSPH1&refig=6715f89b936347ebbd2983bcf056ea94&pc=U531");
        // 连接上这个网络 必须保证网络畅通
        URLConnection con = url.openConnection();
        // 创建一个对象去读网络中的数据
        BufferedReader br = new BufferedReader(new InputStreamReader(con.getInputStream()));
        String line;
        String regex="[1-9]\\d{17}";
        Pattern pattern = Pattern.compile(regex);
        //获取正则表达式对象
        while ((line = br.readLine()) != null) {
            //拿着文本匹配器的对象matcher按照pattern的规则去读取当前这一行信息
            Matcher matcher = pattern.matcher(line);
            while (matcher.find()) {
                System.out.println(matcher.group());
            }

        }
        // 关闭BufferedReader
        br.close();
    }
}
