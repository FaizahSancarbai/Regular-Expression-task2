import java.io.*;
import java.util.regex.*;

public class StudentFilter {


    public static void filterStudentsWithFive(String inputPath, String outputPath)
            throws IOException {

        Pattern pattern = Pattern.compile(".*5.*");

        try (
                BufferedReader reader = new BufferedReader(new FileReader(inputPath));
                BufferedWriter writer = new BufferedWriter(new FileWriter(outputPath))
        ) {
            String line;
            while ((line = reader.readLine()) != null) {
                Matcher matcher = pattern.matcher(line);
                if (matcher.matches()) {
                    writer.write(line);
                    writer.newLine();
                }
            }
        }
    }
}