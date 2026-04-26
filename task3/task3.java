import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class task3 {

    public static void main(String[] args) throws IOException {


        String valuesPath = args[0];
        String testsPath = args[1];
        String reportPath = args[2];

        List<String> valuesLines = Files.readAllLines(Paths.get(valuesPath));
        List<String> testsLines = Files.readAllLines(Paths.get(testsPath));

        HashMap<Integer, String> values = readValues(valuesLines);

        List<String> reportLines = fillTests(testsLines, values);

        Files.write(Paths.get(reportPath), reportLines);
    }

    private static HashMap<Integer, String> readValues(List<String> lines) {
        HashMap<Integer, String> values = new HashMap<>();

        int currentId = -1;

        for (String line : lines) {
            String clearLine = line.trim();

            if (clearLine.startsWith("\"id\"")) {
                currentId = getNumberFromLine(clearLine);
            }

            if (clearLine.startsWith("\"value\"")) {
                String value = getTextFromLine(clearLine);
                values.put(currentId, value);
            }
        }

        return values;
    }

    private static List<String> fillTests(List<String> lines, HashMap<Integer, String> values) {
        List<String> result = new ArrayList<>();

        int currentId = -1;

        for (String line : lines) {
            String clearLine = line.trim();

            if (clearLine.startsWith("\"id\"")) {
                currentId = getNumberFromLine(clearLine);
            }

            if (clearLine.startsWith("\"value\"")) {
                String newValue = values.get(currentId);

                if (newValue != null) {
                    String comma = "";

                    if (clearLine.endsWith(",")) {
                        comma = ",";
                    }

                    String spaces = getSpaces(line);

                    line = spaces + "\"value\": \"" + newValue + "\"" + comma;
                }
            }

            result.add(line);
        }

        return result;
    }

    private static int getNumberFromLine(String line) {
        String number = "";

        for (int i = 0; i < line.length(); i++) {
            char symbol = line.charAt(i);

            if (Character.isDigit(symbol)) {
                number = number + symbol;
            }
        }

        return Integer.parseInt(number);
    }

    private static String getTextFromLine(String line) {
        int colonIndex = line.indexOf(":");
        int firstQuote = line.indexOf("\"", colonIndex);
        int secondQuote = line.indexOf("\"", firstQuote + 1);

        return line.substring(firstQuote + 1, secondQuote);
    }

    private static String getSpaces(String line) {
        String spaces = "";

        for (int i = 0; i < line.length(); i++) {
            if (line.charAt(i) == ' ') {
                spaces = spaces + " ";
            } else {
                break;
            }
        }

        return spaces;
    }

}