package Prepare;

import java.util.Scanner;

public class PhuongTrinhBac2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double a, b, c;

        System.out.print("Nhap a: ");
        a = sc.nextDouble();

        System.out.print("Nhap b: ");
        b = sc.nextDouble();

        System.out.print("Nhap c: ");
        c = sc.nextDouble();

        // Truong hop a = 0
        if (a == 0){
            if (b == 0){
                if (c == 0){
                    System.out.println("=> Vo so nghiem");
                } else {
                    System.out.println("=> Vo nghiem");
                }
            } else {
                double x = -c / b;
                System.out.println("=> Nghiem x = " + x);
            }
        } 
        else {
            double delta = b*b - 4*a*c;

            if (delta < 0){
                System.out.println("=> Vo nghiem");
            } 
            else if (delta == 0){
                double x = -b / (2*a);
                System.out.println("=> Nghiem kep x1 = x2 = " + x);
            } 
            else {
                double x1 = (-b + Math.sqrt(delta)) / (2*a);
                double x2 = (-b - Math.sqrt(delta)) / (2*a);

                System.out.println("=> x1 = " + x1);
                System.out.println("=> x2 = " + x2);
            }
        }

        System.out.println("XONG!!!");
    }
}