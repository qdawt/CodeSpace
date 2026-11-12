package J05020;

import java.util.Arrays;
import java.util.Scanner;

public class main2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        SinhVien[] sv = new SinhVien[n];
        for(int i = 0;i<n;i++){
            String masv = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            String lop = sc.nextLine().trim();
            String email = sc.nextLine().trim();
            sv[i] = new SinhVien(masv, ten, lop, email);
        }
        Arrays.sort(sv);
        for(int i = 0;i<n;i++){
            System.out.println(sv[i]);
        }
    }
}

class SinhVien implements Comparable<SinhVien> {
    private String masv;
    private String ten;
    private String lop;
    private String email;
    public SinhVien(String masv, String ten, String lop, String email) {
        this.masv = masv;
        this.ten = ten;
        this.lop = lop;
        this.email = email;
    }
    @Override 
    public int compareTo(SinhVien other){
        int cmp = this.lop.compareTo(other.lop);
        if( cmp != 0 ){
            return cmp;
        }
        return this.masv.compareTo(other.masv);
    }
    @Override 
    public String toString(){
        return String.format("%s %s %s %s", masv, ten, lop, email);
    }
}
