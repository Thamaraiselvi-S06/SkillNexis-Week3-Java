import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

class Employee {

    int id;
    String name;
    String department;
    double salary;

    Employee(int id, String name, String department, double salary) {

        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    void display() {

        System.out.println("Employee ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Salary: " + salary);
    }
}

public class EmployeeManagement {

    static ArrayList<Employee> employees = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    static String fileName = "employees.txt";

    public static void main(String[] args) {

        loadEmployees();

        int choice = 0;

        do {

            System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Display Employees");
            System.out.println("3. Save Employees");
            System.out.println("4. Load Employees");
            System.out.println("5. Exit");

            try {

                System.out.print("Enter your choice: ");
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        addEmployee();
                        break;

                    case 2:
                        displayEmployees();
                        break;

                    case 3:
                        saveEmployees();
                        break;

                    case 4:
                        loadEmployees();
                        break;

                    case 5:
                        saveEmployees();
                        System.out.println("Thank You!");
                        System.out.println("Exiting Program...");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid number!");

            }

        } while (choice != 5);

        sc.close();
    }

    static void addEmployee() {

        try {

            System.out.print("Enter Employee ID: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Department: ");
            String department = sc.nextLine();

            System.out.print("Enter Salary: ");
            double salary = Double.parseDouble(sc.nextLine());

            if (id <= 0 || salary < 0 ||
                name.trim().isEmpty() || department.trim().isEmpty()) {
                System.out.println("Invalid Employee Details!");
                return;
            }

            Employee emp = new Employee(id, name, department, salary);

            employees.add(emp);

            System.out.println("Employee Added Successfully!");

        } catch (NumberFormatException e) {

            System.out.println("Invalid Input! Enter correct values.");

        }
    }

    static void displayEmployees() {

        if (employees.isEmpty()) {

            System.out.println("No Employee Records Found!");

        } else {

            System.out.println("\n===== EMPLOYEE DETAILS =====");

            for (Employee e : employees) {

                e.display();

                System.out.println("----------------------");
            }
        }
    }

    static void saveEmployees() {

        try {

            FileWriter fw = new FileWriter(fileName);

            for (Employee e : employees) {

                fw.write(e.id + "," + e.name + "," +
                         e.department + "," + e.salary + "\n");
            }

            fw.close();

            System.out.println("Employee Data Saved Successfully!");

        } catch (IOException e) {

            System.out.println("File Error: " + e.getMessage());
        }
    }

    static void loadEmployees() {

        try {

            employees.clear();

            File file = new File(fileName);

            if (!file.exists()) {

                System.out.println("Employee File Not Found!");
                return;
            }

            BufferedReader br = new BufferedReader(
                new FileReader(fileName));

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                if (data.length == 4) {

                    int id = Integer.parseInt(data[0]);
                    String name = data[1];
                    String department = data[2];
                    double salary = Double.parseDouble(data[3]);

                    Employee emp = new Employee(
                        id, name, department, salary);

                    employees.add(emp);
                }
            }

            br.close();

            System.out.println("Employee Data Loaded Successfully!");

        } catch (IOException | NumberFormatException e) {

            System.out.println("Error Loading File: " + e.getMessage());
        }
    }
}
