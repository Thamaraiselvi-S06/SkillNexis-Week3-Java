
import java.io.File;
import java.util.Scanner;

public class WordCount {
    public static void main(String[] args) {

        try {
            File file = new File("input.txt");
            Scanner sc = new Scanner(file);

            int count = 0;

            while (sc.hasNext()) {
                sc.next();
                count++;
            }

            sc.close();

            System.out.println("Total number of words: " + count);
        }
        catch (Exception e) {
            System.out.println("File not found.");
        }
    }
}
