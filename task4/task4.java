import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class task4 {

    public static void main(String[] args) throws FileNotFoundException {
        String filePath = args[0];

        ArrayList<Long> numbers = new ArrayList<>();

        Scanner scanner = new Scanner(new File(filePath));

        while (scanner.hasNextLong()) {
            long number = scanner.nextLong();
            numbers.add(number);
        }

        scanner.close();

        Collections.sort(numbers);

        long median = numbers.get(numbers.size() / 2);

        long moves = 0;

        for (int i = 0; i < numbers.size(); i++) {
            long difference = Math.abs(numbers.get(i) - median);
            moves = moves + difference;
        }

        if (moves <= 20) {
            System.out.print(moves);
        } else {
            System.out.print("20 ходов недостаточно для приведения всех элементов массива к одному числу");
        }
    }
}