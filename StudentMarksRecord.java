
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class StudentMarksRecord {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> marks = new ArrayList<>();

        System.out.println("Student Marks Record");

        for (int i = 1; i <= 5; i++) {

            System.out.print("Enter mark " + i + ": ");
            int mark = sc.nextInt();

            marks.add(mark);
        }

        System.out.println("\nAll Student Marks: " + marks);

        int highest = Collections.max(marks);

        int lowest = Collections.min(marks);

        System.out.println("Highest Marks: " + highest);

        System.out.println("Lowest Marks: " + lowest);

        sc.close();
    }
}
