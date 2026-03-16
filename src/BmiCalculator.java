import java.util.Scanner;

public class BmiCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double weight, height, bmi;
        System.out.println("Your weight (kg): ");
        weight = sc.nextDouble();

        System.out.println("Your height (m): ");
        height = sc.nextDouble();

        bmi = weight / (height * height);
        System.out.printf("%-20s%s", "bmi", "Interpretation\n");

        if (bmi < 18) {
            System.out.printf("%-20s%s", bmi, "Underweight\n");
        } else if (bmi < 25) {
            System.out.printf("%-20s%s", bmi, "Normal weight\n");
        } else  if (bmi < 30) {
            System.out.printf("%-20s%s", bmi, "Overweight\n");
        } else {
            System.out.printf("%-20s%s", bmi, "Obese\n");
        }
    }
}
