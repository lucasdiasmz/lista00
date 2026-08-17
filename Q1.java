import java.util.Scanner;

public class Q1 {
    public static void main(String[] args) {
        System.out.print("Digite seu número: ");
        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();

        int f = 1;

        for (int i = num; i > 0; i--) {
            f *= i;
        }

        System.out.println("O fatorial de " + num + " é " + f);
    }
}