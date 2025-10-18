package IO流;

import java.io.*;

public class 知识点46 {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        ObjectInputStream ois = new ObjectInputStream
                (new FileInputStream("C:\\Users\\13296\\" +
                        "Desktop\\exo\\10.txt"));
        知识点43.baby b1 = (知识点43.baby) ois.readObject();
        知识点43.baby b2 = (知识点43.baby) ois.readObject();
        知识点43.baby b3 = (知识点43.baby) ois.readObject();
        System.out.println(b1);
        System.out.println(b2);
        System.out.println(b3);
        ois.close();
    }
}
