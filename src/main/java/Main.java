// import static org.junit.jupiter.api.Assertions.assertEquals;

// import org.junit.jupiter.api.Test;

import java.util.Scanner;

public class Main {
  // declare two variables of type double
  public static void main(String[] args) {

    Scanner scan = new Scanner(System.in);

    double num1;
    double num2;
    int num3;
    int num4;
    double addition;
    double subtraction;
    double multiplication;
    int modulus;
    double division;

    System.out.println("Please enter number 1: ");

    while (!scan.hasNextDouble()) {
      System.out.println("Invalid input.");
      System.out.println("Please enter number 1: ");
      scan.next();
    }

    num1 = scan.nextDouble();

    System.out.println("Please enter number 2: ");

    while (!scan.hasNextDouble()) {
      System.out.println("Invalid input.");
      System.out.println("Please enter number 2: ");
      scan.next();
    }

    num2 = scan.nextDouble();

    System.out.println("Please enter number 3: ");

    while (!scan.hasNextInt()) {
      System.out.println("Invalid input.");
      System.out.println("Please enter number 3: ");
      scan.next();
    }

    num3 = scan.nextInt();

    System.out.println("Please enter number 4: ");

    while (!scan.hasNextInt()) {
      System.out.println("Invalid input.");
      System.out.println("Please enter number 4: ");
      scan.next();
    }

    num4 = scan.nextInt();

    while (num2 == 0) {
      System.out.println("Invalid input.");
      System.out.println("Please enter number 2: ");
      num2 = scan.nextDouble();

    }

    while (num4 == 0) {
      System.out.println("Invalid input.");
      System.out.println("Please enter number 4: ");
      num4 = scan.nextInt();
    }

    scan.close();

    addition = num1 + num2;
    System.out.println("number_1 + number_2 = " + addition);
    subtraction = num1 - num2;
    System.out.println("number_1 - number_2 = " + subtraction);
    multiplication = num1 * num2;
    System.out.println("number_1 * number_2 = " + multiplication);
    modulus = num3 % num4;
    System.out.println("number_3 % number_4 = " + modulus);

  }
  // @Test
  // void addition() {
  // assertEquals(2, 1 + 1);
  // }
}