package IO流;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.ReUtil;
import cn.hutool.http.HttpUtil;

import java.util.*;

public class 知识点70 {
    public static void main(String[] args) {
        /*
        * 刚才写那么多代码
        * 其实可以利用糊涂包生成代码
        *
        * */
        //1.定义网址
        String familyNameNet = "https://hanyu.baidu.com/shici/detail?pid=0b2f26d4c0ddb3ee693fdb1137ee1b0d&from=kg0";
        String NameNet = "https://wenku.baidu.com/view/d338cf3a3086bceb19e8b8f67c1cfad6185fe9bb.html?_wkts_=1739184606681";
        //2.爬取数据
        String xing = HttpUtil.get(familyNameNet);
        String ming = HttpUtil.get(NameNet);
        //3.利用正则获取数据
        List<String> familylist = ReUtil.findAll("([\\u4E00-\\u9FA5]{4})(，|。)", xing, 1);
        List<String> namelist = ReUtil.findAll("([\\u4E00-\\u9FA5]{3})(、)", ming, 1);
        //4.处理数据
        //姓氏:把每个姓氏拆开添加在集合中
        ArrayList<String> familyNamelist = new ArrayList<>();
        for (String string : familylist) {
            //string:赵钱孙李...
            for (int i = 0; i < string.length(); i++) {
                char c = string.charAt(i);
                familyNamelist.add(c + "");
            }
        }
       // System.out.println(familyNamelist);
       // System.out.println("==========================");
        //名字:不要第一个字(张吉惟-->吉惟)
        ArrayList<String> Namelist = new ArrayList<>();

        for (String string : namelist) {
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
        ArrayList<String> infos = getInfos(familyNamelist, boy, girl, 80000, 80000);
        //System.out.println(infos);
        //6.写出数据
        FileUtil.writeLines(infos,"C:\\Users\\13296\\Desktop\\123\\name.txt","UTF-8");





    }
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
}
