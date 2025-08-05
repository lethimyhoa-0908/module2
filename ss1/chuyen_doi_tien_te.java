package ss1;

import java.util.Scanner;
public class chuyen_doi_tien_te {
    public static void main(String[] args) {
        System.out.println("Nhap so tien USD");
        double USDtoVND = 26000;
        Scanner sc = new Scanner(System.in);
        double USD = sc.nextDouble();
        System.out.println("So tien tu USD sang VND la: " + USD * USDtoVND );
    }
}
