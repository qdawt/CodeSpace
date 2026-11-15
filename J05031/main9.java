package J05031;

import java.util.Arrays;
import java.util.Scanner;

public class main9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        SinhVien[] sv = new SinhVien[n];
        for(int i = 0;i<n;i++){
            String masv = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            String lop = sc.nextLine().trim();
            double diem1 = Double.parseDouble(sc.nextLine().trim());
            double diem2 = Double.parseDouble(sc.nextLine().trim());
            double diem3 = Double.parseDouble(sc.nextLine().trim());
            sv[i] = new SinhVien(masv, ten, lop, diem1, diem2, diem3);
        }
        Arrays.sort(sv);
        for(int i = 0;i<n;i++){
            System.out.println((i+1) + " " + sv[i]);
        }
    }
}

class SinhVien implements Comparable<SinhVien>{
    private String masv;
    private String ten;
    private String lop;
    private double diem1;
    private double diem2;
    private double diem3;
    public SinhVien(String masv, String ten, String lop, double diem1, double diem2, double diem3) {
        this.masv = masv;
        this.ten = ten;
        this.lop = lop;
        this.diem1 = diem1;
        this.diem2 = diem2;
        this.diem3 = diem3;
    }
    @Override 
    public int compareTo(SinhVien other){
        return this.ten.compareTo(other.ten);
    }
    @Override 
    public String toString(){
        return String.format("%s %s %s %.1f %.1f %.1f", masv, ten, lop, diem1, diem2, diem3);
    }
}
