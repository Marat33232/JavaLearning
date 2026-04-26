import java.io.File;
import java.io.FileNotFoundException;
import java.util.Locale;
import java.util.Scanner;


public class task2 {

    public static void main(String[] args) throws FileNotFoundException {
        Scanner ellipseFile = new Scanner(new File(args[0]));

        double centerX = ellipseFile.nextDouble();
        double centerY = ellipseFile.nextDouble();

        double radiusX = ellipseFile.nextDouble();
        double radiusY = ellipseFile.nextDouble();

        ellipseFile.close();

        Scanner pointFile = new Scanner(new File(args[1]));
        while (pointFile.hasNextDouble()) {
            double x = pointFile.nextDouble();
            double y = pointFile.nextDouble();

            int res = checkPoint(x, y, centerX, centerY, radiusX, radiusY);

            System.out.println(res);
        }

        pointFile.close();

    }

    private static int checkPoint(double x, double y, double centerX, double centerY, double radiusX, double radiusY) {
        double dx = x - centerX;
        double dy = y - centerY;

        double value = (dx * dx) / (radiusX * radiusX) + (dy * dy) / (radiusY * radiusY);

        if (value == 1) {
            return 0;
        }

        if (value < 1) {
            return 1;
        }


        return 2;

    }
}

