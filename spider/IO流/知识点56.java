package IO流;

import java.io.*;
import java.nio.charset.Charset;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public class 知识点56 {
    public static void main(String[] args) throws IOException {
        // 1. 写一个 File 表示要解压的压缩包
        File zipFile = new File("C:\\Users\\13296\\Desktop\\sys.zip");
        // 2. 创建一个 File 表示要解压的目的地
        File destDir = new File("C:\\Users\\13296\\Desktop\\123");

        unzip(zipFile, destDir, Charset.forName("GBK")); // 如果压缩包是 GBK 编码
    }

    public static void unzip(File zipFile, File destDir, Charset charset) throws IOException {
        if (!zipFile.exists()) {
            throw new FileNotFoundException("压缩包文件不存在：" + zipFile.getAbsolutePath());
        }
        if (!destDir.exists()) {
            destDir.mkdirs(); // 创建目标文件夹
        }

        // 使用 ZipFile 指定字符集读取压缩包
        try (ZipFile zip = new ZipFile(zipFile, charset)) {
            Enumeration<? extends ZipEntry> entries = zip.entries();
            while (entries.hasMoreElements()) {
                ZipEntry entry = entries.nextElement();
                System.out.println("正在解压: " + entry.getName());

                File outFile = new File(destDir, entry.getName());
                if (entry.isDirectory()) {
                    // 创建目录
                    outFile.mkdirs();
                } else {
                    // 创建文件
                    File parent = outFile.getParentFile();
                    if (!parent.exists()) {
                        parent.mkdirs();
                    }

                    try (InputStream in = zip.getInputStream(entry);
                         FileOutputStream out = new FileOutputStream(outFile)) {
                        byte[] buffer = new byte[1024];
                        int len;
                        while ((len = in.read(buffer)) > 0) {
                            out.write(buffer, 0, len);
                        }
                    }
                }
            }
        }
    }
}
