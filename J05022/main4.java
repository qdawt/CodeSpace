package J05022;

import java.util.ArrayList;
import java.util.Scanner;

public class main4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<SinhVien> sv = new ArrayList<>();
        int n = Integer.parseInt(sc.nextLine().trim());
        for(int i = 0;i<n;i++){
            String masv = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            String lop = sc.nextLine().trim();
            String email = sc.nextLine().trim();
            sv.add(new SinhVien(masv, ten, lop, email));
        }
        int q = Integer.parseInt(sc.nextLine().trim());
        for(int i = 0;i<q;i++){
            String lop = sc.nextLine().trim();
            System.out.println("DANH SACH SINH VIEN LOP " + lop + ":");
            for(SinhVien x : sv){
                if(x.getlop().equals(lop)){
                    System.out.println(x);
                }
            }
        }
        sc.close();
    }
}

class SinhVien{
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
    public String getlop(){
        return lop;
    }
    @Override 
    public String toString(){
        return String.format("%s %s %s %s", masv, ten, lop, email);
    }
}
