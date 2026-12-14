
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;

public class FileReadWrite {
    public static void main(String[] args) {

        try {
            FileWriter fw = new FileWriter("output.txt");

            fw.write("Welcome to Java Programming.");

            fw.close();

            System.out.println("Data written successfully!");

            FileReader fr = new FileReader("output.txt");

            int ch;

            System.out.println("File content:");

            while ((ch = fr.read()) != -1) {
                System.out.print((char) ch);
            }

            fr.close();

            System.out.println();
            System.out.println("File read successfully!");

        }
        catch (IOException e) {
            System.out.println("An error occurred.");
        }
    }
}
