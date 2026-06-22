import java.util.Scanner;

public class Gioi2 {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Nhap chieu dai va chieu rong cua hinh chu nhat:");
        System.out.println("width = ");
        float a = Float.parseFloat(scanner.nextLine());
        System.out.println("height = ");
        float b = Float.parseFloat(scanner.nextLine());


        System.out.printf("Dien tich = %.2f\n", a * b);
        System.out.printf("Chu vi  = %.2f\n", (a+b)*2);

    }
}
