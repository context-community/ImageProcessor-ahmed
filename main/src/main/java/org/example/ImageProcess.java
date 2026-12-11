package org.example;

import java.awt.*;
import java.awt.image.BufferedImage;

public class ImageProcess {

    public int getbrightness(int red, int blue, int green){

        return (red + blue + green) / 3;

    }

    public Color threshold(int brightness){

        return brightness < 128 ? Color.BLACK : Color.WHITE;

    }

    private Color convertToBlackAndWhite(int red, int green, int blue){


        int brightness = getbrightness(red, blue, green);

        Color newColor = threshold(brightness);

        return newColor;

    }

    private void processPexil(BufferedImage sourceImage, BufferedImage newImage,int x, int y){

        Color color = new Color(sourceImage.getRGB(x,y));


        Color newColor = convertToBlackAndWhite(color.getRed(),color.getGreen(),color.getBlue());

        newImage.setRGB(x, y, newColor.getRGB());

    }

    public BufferedImage processing(BufferedImage bufferedImage){

        int width = bufferedImage.getWidth();
        int height = bufferedImage.getHeight();


        BufferedImage imageAfterProcessing = new BufferedImage(width,height,BufferedImage.TYPE_INT_RGB);

        for(int y = 0; y < height; y++){

            for(int x = 0; x < width; x++) {

                processPexil(bufferedImage, imageAfterProcessing, x, y);

            }

        }

        return imageAfterProcessing;

    }

}
