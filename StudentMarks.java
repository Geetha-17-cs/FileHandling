import java.io.FileWriter;
import java.io.IOException;

public class StudentMarks {

    public static void main(String[] args) {

        try {
            FileWriter writer = new FileWriter("StudentMarks.csv");

            writer.write("Roll No,Name,Java,Python,Total\n");
            writer.write("101,Rose,85,90,175\n");
            writer.write("102,John,78,88,166\n");
            writer.write("103,Alice,92,95,187\n");

            writer.close();

            System.out.println("StudentMarks.csv created successfully!");

        } catch (IOException e) {
            System.out.println(e);
        }
    }
}