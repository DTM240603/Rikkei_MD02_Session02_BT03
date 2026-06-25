import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập n: ");
        int n = sc.nextInt();

        int sum = 0;
        while (n != 0) {
            int t = n % 10;
            sum += t;
            n = n / 10;
        }
        System.out.printf("Tổng các chữ số là: %d", Math.abs(sum));
    }
}