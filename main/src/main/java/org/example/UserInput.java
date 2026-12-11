package org.example;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class UserInput {

    private String path;
    private BufferedImage bufferedImage;



    public void setPath(String path) {
        this.path = path;
    }


    public void setBufferedImage(BufferedImage bufferedImage) {
        this.bufferedImage = bufferedImage;
    }

    public BufferedImage getBufferedImage() {
        return bufferedImage;
    }

    public String getPath() {
        return path;
    }


    public File getFileFromCMD(){

        Scanner scanner = new Scanner(System.in);

        String path = scanner.nextLine();

        File file = new File(path);


        return file;

    }

    public void getImageFromFile(File file) throws IOException {

        setBufferedImage(ImageIO.read(file));

    }


}
