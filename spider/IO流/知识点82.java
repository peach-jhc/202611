package IO流;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

public class 知识点82 {
    public static void main(String[] args) throws IOException {
        //properties和io流结合的操作

        //1.创建对象
        Properties ps = new Properties();
        //2.添加数据
        ps.put("吉航程","99");
        ps.put("吉中华","99");
        ps.put("黄燕飞","99");
        ps.put("吉培瑞","99");
        //3.键值对方是写入本地文件中(老方法)
        /*Set<Map.Entry<Object, Object>> entries = ps.entrySet();
        BufferedWriter bw = new BufferedWriter(new FileWriter("C:\\Users\\13296\\Desktop\\123\\properties.txt"));
        for (Map.Entry<Object, Object> entry : entries) {
            Object value = entry.getValue();
            Object key = entry.getKey();
            bw.write(key + "=" + value);
            bw.newLine();
        }
        bw.close();0*/
        //4.键值对方是写入本地文件中(用properties特有方法)
        OutputStreamWriter osw = new OutputStreamWriter(new FileOutputStream("C:\\Users\\13296\\Desktop\\123\\properties.txt"), StandardCharsets.UTF_8);
        ps.store(osw,"must");
        osw.close();

    }
}
