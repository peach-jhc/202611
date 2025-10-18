package IO流;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

//拷贝且加密 密匙2
public class 知识点20 {
    public static void main(String[] args) throws IOException {
        // 源文件夹路径
        File f1 = new File("C:\\Users\\13296\\Desktop\\exo");
        // 目标文件夹路径
        File f2 = new File("C:\\Users\\13296\\Desktop\\exo1");

        // 如果目标文件夹不存在，创建它
        if (!f2.exists()) {
            f2.mkdirs();
        }

        // 调用递归方法进行文件夹拷贝
        copy(f1, f2);

        System.out.println("文件夹拷贝完成！");
    }

    private static void copy(File f1, File f2) throws IOException {
        // 获取源文件夹中的文件和子文件夹
        File[] files = f1.listFiles();
        if (files != null) { // 如果文件夹不为空
            for (File file : files) {
                if (file.isFile()) {
                    // 如果是文件，直接拷贝
                    FileInputStream fis = new FileInputStream(file); // 对具体的文件调用 FileInputStream
                    FileOutputStream fos = new FileOutputStream(new File(f2, file.getName())); // 目标文件路径
                    byte[] buf = new byte[1024 * 1024]; // 缓冲区
                    int len;
                    while ((len = fis.read(buf)) != -1) {
                        for (int i = 0; i < len; i++) {
                            buf[i] ^= 2; // 异或加密/解密，密钥为 2
                        }
                        fos.write(buf, 0, len);
                    }
                    fos.close();
                    fis.close();
                } else if (file.isDirectory()) {
                    // 如果是子文件夹，递归调用 copy 方法
                    File newDir = new File(f2, file.getName());
                    if (!newDir.exists()) {
                        newDir.mkdirs(); // 创建目标子文件夹
                    }
                    copy(file, newDir); // 递归处理
                }
            }
        }
    }
}


