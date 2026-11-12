package J05024;

import java.util.ArrayList;
import java.util.Scanner;

public class main6 {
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
            String nganh = sc.nextLine().trim();
            System.out.println("DANH SACH SINH VIEN NGANH " + nganh.toUpperCase() + ":");
            for(SinhVien x : sv){
                if(x.nganh().equalsIgnoreCase(nganh)){
                    System.out.println(x);
                }
            }
        }
        sc.close();
    }
}

class SinhVien {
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
    public String nganh(){
        if(masv.substring(3,7).equals("DCCN")){
            if(lop.startsWith("E")) return "";
            return "Cong nghe thong tin";
        }
        else if(masv.substring(3,7).equals("DCKT")) return "Ke Toan";
        else if(masv.substring(3,7).equals("DCAT")){
            if(lop.startsWith("E")) return "";
            return "An toan thong tin";
        }
        else if(masv.substring(3,7).equals("DCVT")) return "Vien thong";
        else return "Dien tu";
    }
    @Override 
    public String toString(){
        return String.format("%s %s %s %s", masv, ten, lop, email);
    }
}
