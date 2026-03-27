package Prepare;

import java.util.Scanner;

public class giaTriTamGiac {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double a, b, c;

        System.out.print("Nhap canh a: ");
        a = sc.nextDouble();

        System.out.print("Nhap canh b: ");
        b = sc.nextDouble();

        System.out.print("Nhap canh c: ");
        c = sc.nextDouble();

        // Kiem tra tam giac
        if (a + b > c && a + c > b && b + c > a){

            double P = a + b + c;
            double p = P / 2;

            double S = Math.sqrt(p * (p - a) * (p - b) * (p - c));

            System.out.println("\n=> Day la tam giac!");
            System.out.println("=> Chu vi = " + P);
            System.out.println("=> Dien tich = " + S);

        } else {
            System.out.println("\n=> Khong phai tam giac!");
        }

        System.out.println("XONG!!!");
    }
}