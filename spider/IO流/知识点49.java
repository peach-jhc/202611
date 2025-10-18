package IO流;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;

public class 知识点49 {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        //这个时候读取的类型就是强转成Arraylist类型
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("C:\\Users\\13296" +
                "\\Desktop\\exo\\15.txt"));
        ArrayList<知识点43.baby> arrayList = (ArrayList<知识点43.baby>) ois.readObject();
        for(知识点43.baby qr:arrayList)
        {
            System.out.println(qr);
        }
        ois.close();
    }
}
