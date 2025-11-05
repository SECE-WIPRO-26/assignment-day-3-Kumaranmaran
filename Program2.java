import java.util.Scanner;

public class Program2 {
     public static int countEven(int a, int b, int c, int d, int e) {
        int count = 0;
        if (a % 2 == 0) count++;
        if (b % 2 == 0) count++;
        if (c % 2 == 0) count++;
        if (d % 2 == 0) count++;
        if (e % 2 == 0) count++;
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        int n3 = sc.nextInt();
        int n4 = sc.nextInt();
        int n5 = sc.nextInt();
        int result = countEven(n1, n2, n3, n4, n5);
        System.out.println(result);
    }
}
