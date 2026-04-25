import java.util.Scanner;

public class Level2Programs {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // =========================
        // 1. BASIC CALCULATOR
        // =========================
        System.out.print("Enter first number: ");
        double number1 = sc.nextDouble();

        System.out.print("Enter second number: ");
        double number2 = sc.nextDouble();

        double addition = number1 + number2;
        double subtraction = number1 - number2;
        double multiplication = number1 * number2;
        double division = number1 / number2;

        System.out.println(
                "The addition, subtraction, multiplication, and division value of 2 numbers "
                        + number1 + " and " + number2 + " is "
                        + addition + ", " + subtraction + ", "
                        + multiplication + ", and " + division
        );

        // =========================
        // 2. TRIANGLE AREA
        // =========================
        System.out.print("\nEnter base (cm): ");
        double base = sc.nextDouble();

        System.out.print("Enter height (cm): ");
        double height = sc.nextDouble();

        double areaCm = 0.5 * base * height;

        // convert cm² → inch²
        double areaIn = areaCm / (2.54 * 2.54);

        System.out.println(
                "The Area of the triangle in sq in is " + areaIn +
                " and sq cm is " + areaCm
        );

        sc.close();
    }
}