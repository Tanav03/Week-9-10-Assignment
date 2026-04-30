import java.util.Scanner;

public class q1 {

    public static String getBmiStatus(double weightKg, double heightCm) {
        double heightMeter = heightCm / 100.0;
        double bmi = weightKg / (heightMeter * heightMeter);
        String status;

        if (bmi <= 18.4) {
            status = "Underweight";
        } else if (bmi <= 24.9) {
            status = "Normal";
        } else if (bmi <= 39.9) {
            status = "Overweight";
        } else {
            status = "Obese";
        }

        return String.format("%.2f|%s", bmi, status);
    }

    public static String[][] createBmiTable(double[][] measurements) {
        String[][] result = new String[measurements.length][4];

        for (int index = 0; index < measurements.length; index++) {
            double weightKg = measurements[index][0];
            double heightCm = measurements[index][1];
            String[] bmiStatus = getBmiStatus(weightKg, heightCm).split("\\|");

            result[index][0] = String.format("%.2f", heightCm);
            result[index][1] = String.format("%.2f", weightKg);
            result[index][2] = bmiStatus[0];
            result[index][3] = bmiStatus[1];
        }

        return result;
    }

    public static void displayBmiTable(String[][] table) {
        System.out.printf("%-8s %-10s %-10s %-15s%n", "Height", "Weight", "BMI", "Status");
        System.out.println("------------------------------------------------");

        for (int index = 0; index < table.length; index++) {
            System.out.printf("%-8s %-10s %-10s %-15s%n", table[index][0], table[index][1], table[index][2], table[index][3]);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[][] measurements = new double[10][2];

        for (int index = 0; index < measurements.length; index++) {
            System.out.println("Enter weight in kg for person " + (index + 1) + ":");
            measurements[index][0] = scanner.nextDouble();

            System.out.println("Enter height in cm for person " + (index + 1) + ":");
            measurements[index][1] = scanner.nextDouble();
        }

        String[][] bmiTable = createBmiTable(measurements);

        System.out.println();
        displayBmiTable(bmiTable);

        scanner.close();
    }
}
