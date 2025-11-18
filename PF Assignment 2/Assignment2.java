import java.util.*;

public class Assignment2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char choice;

        do {
            // Main Menu
            System.out.println("---> Main Menu <---");
            System.out.println("1: Question 1 - Validate SSN");
            System.out.println("2: Question 2 - Major and Student Status");
            System.out.println("3: Question 3 - Generate Vehicle Plate Number");
            System.out.println("4: Question 4 - Convert Decimal to Binary");
            System.out.println("5: Question 5 - Global Warming Quiz");
            System.out.println("Press 1–5 to run a program, or 0 to Exit");
            System.out.print("Enter your option: ");

            int option = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (option) {
                case 1:
                    question1(sc);
                    break;
                case 2:
                    question2(sc);
                    break;
                case 3:
                    question3();
                    break;
                case 4:
                    question4(sc);
                    break;
                case 5:
                    question5(sc);
                    break;
                case 0:
                    System.out.println("Exiting the program.");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }

            if (option != 0) {
                System.out.print("Do you want to execute another question (y/n)? ");
                choice = sc.nextLine().charAt(0);
            } else {
                choice = 'n';
            }

        } while (choice == 'y' || choice == 'Y');

        sc.close();
    }

    // --------------------------
    // Question 1: Validate SSN
    // --------------------------
    public static void question1(Scanner sc) {
        System.out.println("Executing Question 1");
        System.out.print("Enter a SSN (format: xxx-xx-xxxx): ");
        String ssn = sc.nextLine();

        if (ssn.matches("\\d{3}-\\d{2}-\\d{4}")) {
            System.out.println(ssn + " is a valid social security number");
        } else {
            System.out.println(ssn + " is an invalid social security number");
        }
    }

    // --------------------------
    // Question 2: Major and Student Status
    // --------------------------
    public static void question2(Scanner sc) {
        System.out.println("Executing Question 2");
        System.out.println("Enter two characters (1st an alphabet, 2nd a number 1–4): ");
        System.out.print("M for Math | C for CS | I for IT\nEnter here: ");
        String input = sc.nextLine().toUpperCase();

        if (input.length() == 2) {
            char major = input.charAt(0);
            char year = input.charAt(1);

            switch (major) {
                case 'M':
                    System.out.print("Mathematics ");
                    break;
                case 'C':
                    System.out.print("Computer Science ");
                    break;
                case 'I':
                    System.out.print("Information Technology ");
                    break;
                default:
                    System.out.println("Invalid input for major.");
                    return;
            }

            switch (year) {
                case '1':
                    System.out.println("Freshman");
                    break;
                case '2':
                    System.out.println("Sophomore");
                    break;
                case '3':
                    System.out.println("Junior");
                    break;
                case '4':
                    System.out.println("Senior");
                    break;
                default:
                    System.out.println("Invalid input for year.");
            }
        } else {
            System.out.println("Invalid input length.");
        }
    }

    // --------------------------
    // Question 3: Generate Vehicle Plate Number
    // --------------------------
    public static void question3() {
        System.out.println("Executing Question 3");
        String plate = generatePlateNumber();
        System.out.println("Generated plate number: " + plate);
    }

    private static String generatePlateNumber() {
        String letters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String digits = "0123456789";
        StringBuilder plate = new StringBuilder();

        for (int i = 0; i < 3; i++) {
            plate.append(letters.charAt((int) (Math.random() * 26)));
        }

        for (int i = 0; i < 4; i++) {
            plate.append(digits.charAt((int) (Math.random() * 10)));
        }

        return plate.toString();
    }

    // --------------------------
    // Question 4: Convert Decimal to Binary
    // --------------------------
    public static void question4(Scanner sc) {
        System.out.println("Executing Question 4");
        System.out.print("Enter a decimal integer: ");
        int decimal = sc.nextInt();
        sc.nextLine(); // consume newline
        System.out.println("Binary value: " + decimalToBinary(decimal));
    }

    private static String decimalToBinary(int n) {
        if (n == 0) return "0";
        StringBuilder binary = new StringBuilder();
        while (n > 0) {
            binary.insert(0, n % 2);
            n /= 2;
        }
        return binary.toString();
    }

    // --------------------------
    // Question 5: Global Warming Quiz (No Arrays)
    // --------------------------
    public static void question5(Scanner sc) {
        System.out.println("Executing Question 5");
        int correctAnswers = 0;

        // Q1
        System.out.println("1. What is the main cause of global warming?");
        System.out.println("1. Natural climate cycles");
        System.out.println("2. Greenhouse gas emissions");
        System.out.println("3. Deforestation");
        System.out.println("4. Volcanic eruptions");
        System.out.print("Enter your answer (1–4): ");
        int ans = sc.nextInt();
        if (ans == 2) correctAnswers++;

        // Q2
        System.out.println("2. Which gas contributes the most to global warming?");
        System.out.println("1. Carbon dioxide");
        System.out.println("2. Methane");
        System.out.println("3. Nitrous oxide");
        System.out.println("4. Water vapor");
        System.out.print("Enter your answer (1–4): ");
        ans = sc.nextInt();
        if (ans == 1) correctAnswers++;

        // Q3
        System.out.println("3. Which sector contributes the most to greenhouse gas emissions?");
        System.out.println("1. Agriculture");
        System.out.println("2. Industry");
        System.out.println("3. Transport");
        System.out.println("4. Energy production");
        System.out.print("Enter your answer (1–4): ");
        ans = sc.nextInt();
        if (ans == 4) correctAnswers++;

        // Q4
        System.out.println("4. What is the estimated global temperature rise by 2100 if no action is taken?");
        System.out.println("1. 0.5°C");
        System.out.println("2. 1°C");
        System.out.println("3. 2°C");
        System.out.println("4. 5°C");
        System.out.print("Enter your answer (1–4): ");
        ans = sc.nextInt();
        if (ans == 3) correctAnswers++;

        // Q5
        System.out.println("5. Which organization is responsible for monitoring climate change science?");
        System.out.println("1. NASA");
        System.out.println("2. United Nations");
        System.out.println("3. IPCC");
        System.out.println("4. Greenpeace");
        System.out.print("Enter your answer (1–4): ");
        ans = sc.nextInt();
        if (ans == 3) correctAnswers++;

        System.out.println("\nYou answered " + correctAnswers + " out of 5 questions.");

        if (correctAnswers == 5) {
            System.out.println("Excellent!");
        } else if (correctAnswers == 4) {
            System.out.println("Very good!");
        } else {
            System.out.println("Time to brush up on your knowledge of global warming.");
        }

        System.out.println("\nSources for this quiz:");
        System.out.println("1. https://www.ipcc.ch/");
        System.out.println("2. https://www.nationalgeographic.com/environment/global-warming/");
        sc.nextLine(); // consume leftover newline
    }
}
