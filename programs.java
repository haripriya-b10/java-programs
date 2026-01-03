import java.util.Scanner;

public class programs {

    // 1. Sum of each row in 2D array
    static void sumOfRows(int[][] a) {
        for (int i = 0; i < a.length; i++) {
            int sum = 0;
            for (int j = 0; j < a[i].length; j++) {
                sum += a[i][j];
            }
            System.out.println("Sum of row " + i + " = " + sum);
        }
    }

    // 2. Sum of each column in 2D array
    static void sumOfColumns(int[][] a) {
        for (int j = 0; j < a[0].length; j++) {
            int sum = 0;
            for (int i = 0; i < a.length; i++) {
                sum += a[i][j];
            }
            System.out.println("Sum of column " + j + " = " + sum);
        }
    }

    // 3. Maximum and Minimum of array
    static void maxMin(int[] a) {
        int max = a[0], min = a[0];
        for (int i = 1; i < a.length; i++) {
            if (a[i] > max) max = a[i];
            if (a[i] < min) min = a[i];
        }
        System.out.println("Maximum = " + max);
        System.out.println("Minimum = " + min);
    }

    // 4. Count zero, positive, negative numbers
    static void countNumbers(int[] a) {
        int zero = 0, pos = 0, neg = 0;
        for (int x : a) {
            if (x == 0) zero++;
            else if (x > 0) pos++;
            else neg++;
        }
        System.out.println("Zero = " + zero);
        System.out.println("Positive = " + pos);
        System.out.println("Negative = " + neg);
    }

    // 5. Sum of diagonal of matrix
    static void sumOfDiagonal(int[][] a) {
        int sum = 0;
        for (int i = 0; i < a.length; i++) {
            sum += a[i][i];
        }
        System.out.println("Sum of diagonal = " + sum);
    }

    // 6. Search element in array
    static void search(int[] a, int key) {
        boolean found = false;
        for (int i = 0; i < a.length; i++) {
            if (a[i] == key) {
                System.out.println("Element found at index " + i);
                found = true;
                break;
            }
        }
        if (!found)
            System.out.println("Element not found");
    }

    // 7. Add two matrices
    static void addMatrix(int[][] a, int[][] b) {
        int[][] c = new int[a.length][a[0].length];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                c[i][j] = a[i][j] + b[i][j];
                System.out.print(c[i][j] + " ");
            }
            System.out.println();
        }
    }

    // 8. Palindrome number
    static boolean isPalindrome(int n) {
        int rev = 0, temp = n;
        while (temp != 0) {
            rev = rev * 10 + temp % 10;
            temp /= 10;
        }
        return n == rev;
    }

    // 9. Armstrong number
    static boolean isArmstrong(int n) {
        int sum = 0, temp = n;
        while (temp != 0) {
            int r = temp % 10;
            sum += r * r * r;
            temp /= 10;
        }
        return sum == n;
    }

    // 10. GCD of two numbers
    static int gcd(int a, int b) {
        while (b != 0) {
            int t = b;
            b = a % b;
            a = t;
        }
        return a;
    }

    // 11. Count digits and sum of digits
    static void countAndSumDigits(int n) {
        int count = 0, sum = 0;
        while (n != 0) {
            int r = n % 10;
            sum += r;
            count++;
            n /= 10;
        }
        System.out.println("Digits = " + count);
        System.out.println("Sum of digits = " + sum);
    }

    // 12. Check prime number
    static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0)
                return false;
        }
        return true;
    }

    // 13. Fibonacci series
    static void fibonacci(int n) {
        int a = 0, b = 1;
        System.out.print("Fibonacci: ");
        for (int i = 1; i <= n; i++) {
            System.out.print(a + " ");
            int c = a + b;
            a = b;
            b = c;
        }
        System.out.println();
    }

    // 14. Factorial of number
    static int factorial(int n) {
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    // 15. Longest of two numbers
    static int longest(int a, int b) {
        return (a > b) ? a : b;
    }

    public static void main(String[] args) {
        System.out.println("Program with Java Functions");
        System.out.println("the factorial of number is:"+factorial(5));
    }
}
