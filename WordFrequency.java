
import java.io.*;
import java.util.*;

public class WordFrequency {
    public static void main(String[] args) {

        try {
            BufferedReader br = new BufferedReader(
                new FileReader("input.txt"));

            HashMap<String, Integer> words = new HashMap<>();

            String line;

            while ((line = br.readLine()) != null) {

                String[] arr = line.toLowerCase().split("\\s+");

                for (String word : arr) {

                    word = word.replaceAll("[^a-z0-9]", "");

                    if (!word.isEmpty()) {
                        words.put(word, words.getOrDefault(word, 0) + 1);
                    }
                }
            }

            br.close();

            FileWriter fw = new FileWriter("output.txt");

            for (String word : words.keySet()) {
                fw.write(word + " : " + words.get(word) + "\n");
            }

            fw.close();

            System.out.println("Word Frequency Count Completed!");
            System.out.println("Output saved in output.txt");

        } catch (IOException e) {
            System.out.println("File Error: " + e.getMessage());
        }
    }
}

