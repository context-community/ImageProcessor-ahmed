package org.example;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws IOException {

        UserInput userInput = new UserInput();
        File file = userInput.getFileFromCMD();
        ImageProcess imageProcess = new ImageProcess();

        userInput.getImageFromFile(file);

        BufferedImage bufferedImage =  imageProcess.processing(userInput.getBufferedImage());

        File imageAfterProcessing = new File("result.jpg");

        ImageIO.write(bufferedImage, "jpg", imageAfterProcessing);


    }
}