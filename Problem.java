import java.util.Scanner;

public class Problem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a, b, c, d, e;

        System.out.println("Enter marks of subject 1: ");
        a = sc.nextInt();
        System.out.println("Enter marks of subject 2: ");
        b = sc.nextInt();
        System.out.println("Enter marks of subject 3: ");
        c = sc.nextInt();
        System.out.println("Enter marks of subject 4: ");
        d = sc.nextInt();
        System.out.println("Enter marks of subject 5: ");
        e = sc.nextInt();

        int sum = a + b + c + d + e;
        System.out.println("Total = " + sum);

        double per = (sum * 100.0) / 500;
        System.out.println("Percentage = " + per);
    }
}