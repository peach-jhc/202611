import java.awt.*;
import java.awt.image.*;
import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;

public class ImageCropper {
    public static void main(String[] args) {
        try {
            // 读取原始图片
            File inputFile = new File("C:\\Users\\13296\\Desktop\\照片\\all .png");
            BufferedImage originalImage = ImageIO.read(inputFile);

            // 图片的总尺寸和每张小图的尺寸
            int totalWidth = originalImage.getWidth();
            int totalHeight = originalImage.getHeight();
            int smallWidth = 232;
            int smallHeight = 221;

            // 横向和纵向切割数量
            int columns = totalWidth / smallWidth;
            int rows = totalHeight / smallHeight;

            // 循环裁剪并保存
            int imageCount = 1;
            for (int row = 0; row < rows; row++) {
                for (int col = 0; col < columns; col++) {
                    // 计算裁剪区域的位置
                    int x = col * smallWidth;
                    int y = row * smallHeight;

                    // 裁剪图片
                    BufferedImage croppedImage = originalImage.getSubimage(x, y, smallWidth, smallHeight);

                    // 保存裁剪后的图片
                    File outputFile = new File("C:\\Users\\13296\\Java code\\basic-code3\\JHC\\pitaya\\JJXf\\output\\" + imageCount + ".png");
                    // 确保输出文件夹存在
                    File outputFolder = new File("C:\\Users\\13296\\Java code\\basic-code3\\JHC\\pitaya\\JJXf\\output\\");
                    if (!outputFolder.exists()) {
                        outputFolder.mkdirs();  // 如果文件夹不存在，创建它
                    }

                    // 使用 PNG 格式保存图片
                    ImageIO.write(croppedImage, "png", outputFile);

                    imageCount++;
                }
            }
            System.out.println("裁剪完成！");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
