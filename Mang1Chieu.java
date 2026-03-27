package Prepare;

import java.util.Scanner;

public class Mang1Chieu {

    int n;
    int[] a;
    Scanner sc = new Scanner(System.in);

    // 1. Nhap mang
    void nhap(){
        System.out.print("- Nhap n: ");
        n = sc.nextInt();
        a = new int[n];

        for (int i = 0; i < n; i++){
            System.out.print("- Nhap a[" + i + "]: ");
            a[i] = sc.nextInt();
        }
    }

    // 2. Hien thi mang
    void hienThi(){
        System.out.print("==> Mang: ");
        for (int i = 0; i < n; i++){
            System.out.print(a[i] + " ");
        }
        System.out.println();
    }

    // 3. Sap xep tang (Bubble Sort)
    void sapXepTang(){
        for (int i = 0; i < n - 1; i++){
            for (int j = 0; j < n - i - 1; j++){
                if (a[j] > a[j+1]){
                    int temp = a[j];
                    a[j] = a[j+1];
                    a[j+1] = temp;
                }
            }
        }
    }

    // 4. Tim Max
    void timMax(){
        int max = a[0];
        for (int i = 1; i < n; i++){
            if (a[i] > max){
                max = a[i];
            }
        }
        System.out.println("--> Max = " + max);
    }

    // 5. Tim Min
    void timMin(){
        int min = a[0];
        for (int i = 1; i < n; i++){
            if (a[i] < min){
                min = a[i];
            }
        }
        System.out.println("--> Min = " + min);
    }

    public static void main(String[] args) {

        Mang1Chieu m = new Mang1Chieu();

        m.nhap();
        m.hienThi();

        m.timMax();
        m.timMin();

        System.out.println("\n--> Mang sau khi sap xep tang:");
        m.sapXepTang();
        m.hienThi();

        System.out.println("XONG!!!");
    }
}