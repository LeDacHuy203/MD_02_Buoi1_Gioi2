import java.util.Scanner;

public class Gioi2 {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Nhap chieu dai va chieu rong cua hinh chu nhat:");
        System.out.println("width = ");
        float a = Float.parseFloat(scanner.nextLine());
        System.out.println("height = ");
        float b = Float.parseFloat(scanner.nextLine());


        System.out.printf("Diện tích: %.2f\n", a * b);
        System.out.printf("Chu vi: %.2f\n", (a+b)*2);

    }
}
