package IO流;

import java.io.IOException;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class 知识点67 {
    public static void main(String[] args) throws IOException {
        /*
         * 写代码要用很数据,这个时候可以用网络爬取制造假数据
         *
         *
         *
         * */

        //1.定义变量记录网址
        String familyNameNet = "https://hanyu.baidu.com/shici/detail?pid=0b2f26d4c0ddb3ee693fdb1137ee1b0d&from=kg0";
        String NameNet = "https://wenku.baidu.com/view/d338cf3a3086bceb19e8b8f67c1cfad6185fe9bb.html?_wkts_=1739184606681";
        //2.爬取数据,把这个网址上所有的数据拼接成一个完整的字符串
        String str = webCrawler(familyNameNet);
        String str2 = webCrawler(NameNet);


        //3.通过正则表达式把符合要求的东西获取出来
        ArrayList<String> familyNameTemplist = getDate(str, "([\\u4E00-\\u9FA5]{4})(，|。)", 1);
        //System.out.println(familyNameTemplist);
        System.out.println("=====================");
        ArrayList<String> NameTemplist = getDate(str2, "([\\u4E00-\\u9FA5]{3})(、)", 1);
        //System.out.println(NameTemplist);
        //4.处理数据
        //姓氏:把每个姓氏拆开添加在集合中
        ArrayList<String> familyNamelist = new ArrayList<>();
        for (String string : familyNameTemplist) {
            //string:赵钱孙李...
            for (int i = 0; i < string.length(); i++) {
                char c = string.charAt(i);
                familyNamelist.add(c + "");
            }
        }
        //名字:不要第一个字(张吉惟-->吉惟)
        ArrayList<String> Namelist = new ArrayList<>();

        for (String string : NameTemplist) {
            StringBuilder builder = new StringBuilder();
            for (int i = 0; i < string.length(); i++) {
                if (i > 0) {
                    StringBuilder append = builder.append(string.charAt(i));

                }

            }
            Namelist.add(builder.toString());
        }
        //System.out.println(Namelist);
        //再把姓名这个集合对半分成男生名字和女生名字
        int x = Namelist.size() / 2;
        List<String> boy = Namelist.subList(0, x);
        List<String> girl = Namelist.subList(x, Namelist.size());

        //5.生成假数据
        //格式:姓名-性别-随机年纪
        ArrayList<String> infos = getInfos(familyNamelist, boy, girl, 1000, 1000);
        System.out.println(infos);


    }

    /*
     * 作用:获取男生和女生信息:例:张三-男-23
     * 形参:三个集合,男生个数,女生个数
     *
     *
     * */
    public static ArrayList<String> getInfos(ArrayList<String> familyNamelist, List<String> boy
            , List<String> girl, int boyCount, int girlCount) {
        //1.生成男生不重复的名字
        HashSet<String> boyns = new HashSet<>();
        while (true) {
            if (boyns.size() == boyCount) {
                break;
            }
            Collections.shuffle(familyNamelist);//打乱姓氏
            Collections.shuffle(boy);//打乱男生姓名
            boyns.add(familyNamelist.get(0) + boy.get(0));
        }
        //2.生成女生不重复的名字
        HashSet<String> girlns = new HashSet<>();
        while (true) {
            if (girlns.size() == girlCount) {
                break;
            }
            Collections.shuffle(familyNamelist);//打乱姓氏
            Collections.shuffle(girl);//打乱女生姓名
            girlns.add(familyNamelist.get(0) + girl.get(0));

        }
        //生成最终格式的姓名
        ArrayList<String> information = new ArrayList<>();
        Random print = new Random();
        for (String string : boyns) {
            int age = print.nextInt(0,10)+18;
            information.add(string+"-男-"+age);
        }
        for (String string : girlns) {
            int age = print.nextInt(0,8)+18;
            information.add(string+"-女-"+age);
        }
        return information;



    }


    /*
     * 作用:根据正则表达式获取大字符串中的数据
     * 参数:大字符串 正则表达式 ???
     * 返回值:真正想要的数据
     * */
    public static ArrayList<String> getDate(String str, String regex, int index) {
        //1.创建集合用于存放数据
        ArrayList<String> list = new ArrayList<>();
        //2.按照正则表达式的规则去大字符串获取数据
        Pattern pattern = Pattern.compile(regex);//获取正则表达式
        //3.从str按照pattern规则读取想要的数据
        Matcher matcher = pattern.matcher(str);
        while (matcher.find()) {
            String group = matcher.group(index);
            list.add(group);

        }
        return list;

    }

    /*
     * 作用:去网址上爬取数据,拼接成一个大字符串
     * 参数:URL
     * 返回值:爬取数据拼接成的字符串
     * */
    public static String webCrawler(String URL) throws IOException {
        //1.定义一个StringBuilder去拼接爬取到的数据
        StringBuilder sb = new StringBuilder();
        //2.创建网址对象用于爬取的
        URL url = new URL(URL);
        //3.连接上这个网址(必须保证网络联通,且网址可以打开)
        URLConnection conn = url.openConnection();
        //4.读取数据
        InputStreamReader isr = new InputStreamReader(conn.getInputStream());//有汉子,字节流转成字符流
        int ch;
        while ((ch = isr.read()) != -1) {
            sb.append((char) ch);
        }
        //5.释放资源
        isr.close();
        //6.把读取的数据进行返回
        return sb.toString();


    }
}

