package BaiTap;

import java.util.Scanner;

class ThiSinh {
    private String HoTen;
    private String NgaySinh;
    private double Diem01, Diem02, Diem03, TongDiem;

    public ThiSinh(String HoTen, String NgaySinh, double Diem01, double Diem02, double Diem03) {
        this.HoTen = HoTen;
        this.NgaySinh = NgaySinh;
        this.Diem01 = Diem01;
        this.Diem02 = Diem02;
        this.Diem03 = Diem03;
        this.TongDiem = Diem01 + Diem02 + Diem03;
    }

    public void showInfo() {
        System.out.printf("%s %s %.1f\n", this.HoTen, this.NgaySinh, this.TongDiem);
    }
}

public class Baitest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String HoTen = sc.nextLine();
        String NgaySinh = sc.nextLine();
        double Diem01 = sc.nextDouble();
        double Diem02 = sc.nextDouble();
        double Diem03 = sc.nextDouble();
        sc.nextLine();
        ThiSinh ts = new ThiSinh(HoTen, NgaySinh, Diem01, Diem02, Diem03);
        ts.showInfo();
        sc.close();
    }
}