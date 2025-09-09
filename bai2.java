import java.util.Scanner;

public class bai2 {
    public static void main(String[] args) {
        double vnd = 26000;
        double usd;
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap so tien usd: ");
        usd = sc.nextDouble();
        double quyDoi = usd * vnd;
        System.out.println("gia tri vnd: " + quyDoi);
    }
}
