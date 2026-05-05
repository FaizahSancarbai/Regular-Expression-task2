import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.*;
import java.nio.file.*;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class StudentFilterTest {

    private File inputFile;
    private File outputFile;

    @BeforeEach
    public void setUp() throws IOException {

        inputFile = File.createTempFile("students_input", ".txt");
        outputFile = File.createTempFile("students_output", ".txt");


        List<String> students = List.of(
                "Alice 5",
                "Bob 3",
                "Charlie 5",
                "Diana 4",
                "Eve 5"
        );

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(inputFile))) {
            for (String student : students) {
                writer.write(student);
                writer.newLine();
            }
        }
    }

    @Test
    public void testFilterStudentsWithFive() throws IOException {
        StudentFilter.filterStudentsWithFive(
                inputFile.getAbsolutePath(),
                outputFile.getAbsolutePath()
        );

        List<String> result = Files.readAllLines(outputFile.toPath());

        assertEquals(3, result.size());
        assertEquals("Alice 5", result.get(0));
        assertEquals("Charlie 5", result.get(1));
        assertEquals("Eve 5", result.get(2));
    }
}
