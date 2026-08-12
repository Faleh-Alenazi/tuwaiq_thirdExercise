import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        //q1
        for (int i = 1; i <= 100; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println("FizzBuzz");
            } else if (i % 3 == 0) {
                System.out.println("Fizz");
            } else if (i % 5 == 0) {
                System.out.println("Buzz");
            } else {
                System.out.println(i);
            }
        }

        //q2
        System.out.print("Input a string: ");
        String str = s.nextLine();
        String reversed = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            reversed = reversed + str.charAt(i);
        }
        System.out.println("Reverse string: " + reversed);

        //q3
        System.out.print("Enter a number: ");
        int num = s.nextInt();
        long factorial = 1;
        for (int i = 1; i <= num; i++) {
            factorial = factorial * i;
        }
        System.out.println("Factorial of " + num + " is: " + factorial);

        //q4
        System.out.print("Enter the base: ");
        int base = s.nextInt();
        System.out.print("Enter the exponent: ");
        int exponent = s.nextInt();
        long result = 1;
        for (int i = 1; i <= exponent; i++) {
            result = result * base;
        }
        System.out.println(base + " raised to the power of " + exponent + " is: " + result);

        //q5
        System.out.print("How many numbers? ");
        int count = s.nextInt();
        int sumEven = 0;
        int sumOdd = 0;
        for (int i = 0; i < count; i++) {
            System.out.print("Enter a number: ");
            int n = s.nextInt();
            if (n % 2 == 0) {
                sumEven = sumEven + n;
            } else {
                sumOdd = sumOdd + n;
            }
        }
        System.out.println("Sum of even numbers: " + sumEven);
        System.out.println("Sum of odd numbers: " + sumOdd);

        //q6
        System.out.print("Enter a positive integer: ");
        int number = s.nextInt();
        boolean isPrime = true;
        if (number <= 1) {
            isPrime = false;
        } else {
            for (int i = 2; i <= number / 2; i++) {
                if (number % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }
        if (isPrime) {
            System.out.println(number + " is a prime number.");
        } else {
            System.out.println(number + " is not a prime number.");
        }

        //q7
        for (int week = 1; week <= 4; week++) {
            System.out.println("Week " + week);
            for (int day = 1; day <= 7; day++) {
                System.out.println("  Day" + day);
            }
        }

        //q8
        s.nextLine();
        System.out.print("Enter a word: ");
        String word = s.nextLine();
        String reversedWord = "";
        for (int i = word.length() - 1; i >= 0; i--) {
            reversedWord = reversedWord + word.charAt(i);
        }
        if (word.equals(reversedWord)) {
            System.out.println(word + " is a palindrome.");
        } else {
            System.out.println(word + " is not a palindrome.");
        }
    }
}