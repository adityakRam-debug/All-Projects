import java.util.*;

class SmartPasswordGenerator {

    // Method to generate password
    static String generatePassword(String name, String pan, String dob) {
        String part1 = name.substring(0, 2).toUpperCase();
        String part2 = pan.substring(0, 4);
        String part3 = dob.replace("/", "").substring(2, 6);

        String symbols = "@#%&!";
        Random r = new Random();
        char sym = symbols.charAt(r.nextInt(symbols.length()));
        int num = r.nextInt(90) + 10;

        return part1 + part2 + part3 + sym + num;
    }

    // Method to check password strength
    static String checkStrength(String password) {
        int score = 0;

        if (password.length() >= 8)
            score++;

        if (password.matches(".*[A-Z].*"))
            score++;

        if (password.matches(".*[0-9].*"))
            score++;

        if (password.matches(".*[@#%&!].*"))
            score++;

        if (score <= 2)
            return "Weak";
        else if (score == 3)
            return "Medium";
        else
            return "Strong";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of users: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= n; i++) {

            System.out.println("\nUser " + i);

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter PAN Number: ");
            String pan = sc.nextLine();

            System.out.print("Enter DOB (DD/MM/YYYY): ");
            String dob = sc.nextLine();

            String password = generatePassword(name, pan, dob);

            System.out.println("Generated Password: " + password);
            System.out.println("Password Strength: " + checkStrength(password));
        }

        sc.close();
    }
}
