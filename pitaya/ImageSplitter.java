import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class ImageSplitter {
    public static void main(String[] args) throws IOException {
        // 大图片路径
        String imagePath = "C:\\Users\\13296\\Desktop\\all.png";
        // 保存分割后小图片的文件夹路径
        String saveDirectory = "C:\\Users\\13296\\Desktop\\SavedImages";

        // 读取大图片
        BufferedImage bigImage = ImageIO.read(new File(imagePath));

        // 打印大图片的宽高，确认图片已被读取
        System.out.println("Big image width: " + bigImage.getWidth() + ", height: " + bigImage.getHeight());

        // 定义分割的宽度和高度 (分为4x4块，调整行列数即可改变切割数)
        int partWidth = bigImage.getWidth() / 4; // 水平分为4块
        int partHeight = bigImage.getHeight() / 4; // 垂直分为4块

        // 初始化计数器
        int count = 1;

        // 逐行和逐列分割图片
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                // 从大图片中提取小图片
                BufferedImage subImage = bigImage.getSubimage(j * partWidth, i * partHeight, partWidth, partHeight);

                // 创建保存的小图片文件路径
                File outputfile = new File(saveDirectory + "\\part_" + count + ".png");

                // 保存小图片
                ImageIO.write(subImage, "png", outputfile);

                // 打印保存路径，确认保存成功
                System.out.println("Saving to: " + outputfile.getAbsolutePath());

                count++;
            }
        }

        System.out.println("图片分割完成！");
    }
}

