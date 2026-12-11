# Image Processor

A simple Java application that processes images by converting them into black and white using pixel-level manipulation.

## Features

- Load an image from a local file path.
- Read and process individual pixels.
- Calculate pixel brightness using RGB color values.
- Convert pixels into black or white based on a brightness threshold.
- Save the processed image as a new file.

## How It Works

The application processes the image pixel by pixel:

1. Reads the input image.
2. Extracts the RGB values of each pixel.
3. Calculates the brightness of each pixel using the average of its Red, Green, and Blue values.
4. Compares the brightness against a threshold of 128:
   - Brightness greater than or equal to 128 → White.
   - Brightness less than 128 → Black.
5. Creates a new black-and-white image and saves it as `result.png`.

## Technologies Used

- Java
- Java AWT (`BufferedImage`, `Color`)
- Java ImageIO

## Getting Started

### Prerequisites

- Java JDK 17 or later.
- Maven (if using Maven to build the project).

### Run the Project

1. Clone the repository:

   ```bash
   git clone https://github.com/context-community/ImageProcessor-ahmed.git
   ```

2. Open the project in your preferred Java IDE.

3. Run the `Main` class.

4. Provide the path to the image you want to process when prompted.

5. The processed image will be saved as `result.png`.
