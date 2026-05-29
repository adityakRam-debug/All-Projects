import java.io.*;
import java.time.LocalDate;
import java.time.Month;
import java.util.*;

class Expense implements Serializable {
    double amount;
    String category;
    LocalDate date;

    Expense(double amount, String category, LocalDate date) {
        this.amount = amount;
        this.category = category;
        this.date = date;
    }

    public String toString() {
        return "Amount: ₹" + amount +
               " | Category: " + category +
               " | Date: " + date;
    }
}

public class PersonalExpenseTracker {

    static ArrayList<Expense> expenses = new ArrayList<>();
    static final String FILE_NAME = "expenses.dat";

    // Add expense
    static void addExpense(double amount, String category, String date) {
        expenses.add(new Expense(amount, category, LocalDate.parse(date)));
    }

    // Display all expenses
    static void displayExpenses() {
        System.out.println("\n--- All Expenses ---");
        for (Expense e : expenses) {
            System.out.println(e);
        }
    }

    // Monthly report
    static void monthlyReport(int month) {
        double total = 0;

        System.out.println("\n--- Monthly Report ---");
        for (Expense e : expenses) {
            if (e.date.getMonthValue() == month) {
                System.out.println(e);
                total += e.amount;
            }
        }

        System.out.println("Total Expense for "
                + Month.of(month) + " = ₹" + total);
    }

    // Highest expense category
    static void highestCategory() {
        HashMap<String, Double> map = new HashMap<>();

        for (Expense e : expenses) {
            map.put(e.category,
                    map.getOrDefault(e.category, 0.0) + e.amount);
        }

        String maxCat = "";
        double max = 0;

        for (String key : map.keySet()) {
            if (map.get(key) > max) {
                max = map.get(key);
                maxCat = key;
            }
        }

        System.out.println("\nHighest Expense Category: "
                + maxCat + " = ₹" + max);
    }

    // Save data
    static void saveData() {
        try {
            ObjectOutputStream out =
                    new ObjectOutputStream(new FileOutputStream(FILE_NAME));

            out.writeObject(expenses);
            out.close();

            System.out.println("\nData Saved Successfully!");
        } catch (Exception e) {
            System.out.println("Error Saving File");
        }
    }

    // Load data
    static void loadData() {
        try {
            ObjectInputStream in =
                    new ObjectInputStream(new FileInputStream(FILE_NAME));

            expenses = (ArrayList<Expense>) in.readObject();
            in.close();

            System.out.println("Data Loaded Successfully!");
        } catch (Exception e) {
            System.out.println("No Previous Data Found");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        loadData();

        System.out.print("Enter number of expenses: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= n; i++) {

            System.out.println("\nExpense " + i);

            System.out.print("Enter Amount: ");
            double amount = sc.nextDouble();
            sc.nextLine();

            System.out.print("Enter Category: ");
            String category = sc.nextLine();

            System.out.print("Enter Date (YYYY-MM-DD): ");
            String date = sc.nextLine();

            addExpense(amount, category, date);
        }

        displayExpenses();

        System.out.print("\nEnter month number for report: ");
        int month = sc.nextInt();

        monthlyReport(month);

        highestCategory();

        saveData();

        sc.close();
    }
}