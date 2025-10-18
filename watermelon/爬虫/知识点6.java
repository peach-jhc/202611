package 爬虫;

public class 知识点6 {
    public static void main(String[] args) {
        //matches:(检查)检查字符串否是满足正则表达式
        //replaceAll:(替换)按照正则表达式的规则进行替换
        //split:(切割)按照正则表达式的规则切割字符 返回值是数组哦
        /*
         * wb:吉航程aosincia冯国梅asoiuhdoiash吉妮妮*/
        //要求1:把字符串三个姓名之间的字母替换成HA
        //要求2:把字符串三个名字切割出来啊
        String wb="吉航程aosinc65ia冯国梅a651soiuh999999999doiash吉妮妮";
        String result1 = wb.replaceAll("[\\w&&[^-]]+", "HA");
        System.out.println(result1);
        //底层细节:方法在底层一样也会创建文本解析器的对象
        //然后从头开始去读取字符串中的内容,只要有满足的,那么就用第二个参数去替换
        String[] split = wb.split("[\\w&&[^-]]+");
        for (int i = 0; i < split.length; i++) {
            System.out.println(split[i]);
        }
        //细节:regex就是正则表达式的意思 如果Java里的方法的参数是这个 那这个方法就一定识别正则表达式的
    }
}
