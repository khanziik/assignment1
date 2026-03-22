import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //____TASK 1
        /*
        int num = sc.nextInt();
        showDigits(num);
        */

        //____TASK 2
        /*int n = sc.nextInt();
        int[] numbers = new int[n];

        System.out.println("Elements:");
        fillArray(numbers, 0, sc);

        double average = findAverage(numbers, n);
        System.out.println(average);

         */

        //____TASK 3
        /*
        int n = sc.nextInt();
        System.out.println(checkPrime(n, 2));

         */
        //____TASK4
        /*
        int n = sc.nextInt();
        System.out.println(findFactorial(n));

         */
        //____TASK5
        /*
        int n = sc.nextInt();
        System.out.println(findFibonacci(n));

         */
        //____TASK6
        /*
        int a = sc.nextInt();
        int n = sc.nextInt();
        System.out.println(findPower(a, n));

         */
        //____TASK7
        /*
        int n = sc.nextInt();
        int[] arr = new int[n];
        fillArray(arr, 0, sc);

        reverseArray(arr, 0, n - 1);
        printArray(arr, 0);

         */
        //____TASK8
        /*
        String s = sc.next();
        System.out.println(isAllDigits(s));

         */
        //____TASK9
        /*
        String input = sc.next();
        System.out.println(countCharacter(input));

         */
        //____TASK10
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println(findGCD(a, b));
    }

    // TASK1 FUNCTION
    public static void showDigits(int n) {
        if (n < 0) {
            n = n * -1;
        }
        if (n < 10) {
            System.out.println(n);
        } else {
            showDigits(n / 10);
            System.out.println(n % 10);
        }
    }

    //TASK2 FUNCTION
    public static void fillArray(int[] arr, int i, Scanner sc) {
        if (i < arr.length) {
            arr[i] = sc.nextInt();
            fillArray(arr, i + 1, sc);
        }
    }
    public static double findSum(int[] arr, int n) {
        if (n <= 0) return 0;
        return findSum(arr, n - 1) + arr[n - 1];
    }
    public static double findAverage(int[] arr, int n) {
        if (n == 0) return 0;
        return findSum(arr, n) / n;
    }

    //TASK3 FUNCTION
    public static String checkPrime(int n, int divisor) {
        if (n <= 1) return "composite";
        if (n <= 3) return "prime";
        if (n % divisor == 0) return "composite";
        if (divisor * divisor > n) return "prime";
        return checkPrime(n, divisor + 1);

    }
    //TASK4 FUNCTION
    public static int findFactorial(int n) {
        if (n <= 1) return 1;
        return n * findFactorial(n - 1);
    }
    //TASK5 FUNCTION
    public static int findFibonacci(int n) {
        if (n == 0) return 0;
        if (n == 1) return 1;
        return findFibonacci(n -1 ) + findFibonacci(n - 2);
    }
    //TASK6 FUNCTION
    public static int findPower(int a, int n) {
        if (n== 0) return 1;
        return a * findPower(a, n - 1);
    }
    //TASK7 FUNCTION
    public static void reverseArray(int[] arr, int start,int end) {
        if (start >= end) return;
        int temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;
        reverseArray(arr, start +1, end - 1);
    }
    public static void printArray(int[] arr, int i){
        if (i >= arr.length) return;
        System.out.print(arr[i] + " ");
        printArray(arr, i + 1);
    }
    //TASK8 FUNCTION
    public static String isAllDigits(String s) {
        if (s.length() == 0) return "yes";
        char first = s.charAt(0);
        if (!Character.isDigit(first)) {
            return "no";
        }
        return isAllDigits(s.substring(1));
    }
    //TASK9 FUNCTION
    public static int countCharacter(String s) {
        if (s.isEmpty()){
            return 0;
        }
        return 1 + countCharacter(s.substring(1));
    }
    //TASK10 FUNCTION
    public static int findGCD(int a, int b) {
        if (b == 0){
            return a;
        }
        return findGCD(b, a % b);
    }
}
