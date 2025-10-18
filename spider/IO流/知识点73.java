package IO流;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class 知识点73 {
    /*
    * 在本地文件实现随机点名,但是男生70%,女生30%
    *
    *
    *
    * */
    public static void main(String[] args) throws IOException {
        //1.读取数据一次读一行
        BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\13296\\Desktop\\123\\name.txt"));
        String x;
        ArrayList<String> list = new ArrayList<>();
        while ((x=br.readLine())!=null) {
            list.add(x);//把数据添加在集合里
        }
        br.close();
        ArrayList<String> callsomeone = callsomeone(list, 100);
        System.out.println(callsomeone);



    }
    /*
     * 作用:用来随机点名
     * 参数:集合,点名次数
     * 返回值:被点到的同学的集合
     * */
    public static ArrayList<String> callsomeone(ArrayList<String> list, int n) {
        ArrayList<String> result = new ArrayList<>();
        int []arr={0,0,0,1,1,1,1,1,1,1};
        int iboy=0;
        int igirl=0;
        Random random=new Random();
        Collections.shuffle(list);//打乱集合
        for (int i = 0; i < n; i++) {
            int i1 = random.nextInt(arr.length);
            if(arr[i1]==0){
                String gril = getgender(list, "女");
                result.add(gril);
                igirl++;
            } else if (arr[i1]==1) {
                String boy = getgender(list, "男");
                result.add(boy);
                iboy++;
            }
        }
        System.out.println("选择男生的数量: " + iboy);
        System.out.println("选择女生的数量: " + igirl);


        return result;
    }
    public static String getgender(ArrayList<String> list,String gender) {
        Collections.shuffle(list);
        for (int i = 0; i < list.size(); i++) {
            String[] split = list.get(i).split("-");
            if (split[1].equals(gender)) {
                return list.get(i);
            }
        }return null;
    }
}
