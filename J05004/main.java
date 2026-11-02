package J05004;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Scanner;
import java.util.Date;

public class main {
    public static void main(String[] args) throws ParseException{
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        SinhVien[] sv = new SinhVien[n];
        SimpleDateFormat fm = new SimpleDateFormat("dd/MM/yyyy");
        for(int i = 0;i<n;i++){
            String ten = sc.nextLine().trim();
            String lop = sc.nextLine().trim();
            String ngaysinh = sc.nextLine().trim();
            Date db = fm.parse(ngaysinh);
            double gpa = Double.parseDouble(sc.nextLine().trim());
            sv[i] = new SinhVien(ten, lop, db, gpa);
        }
        for(int i = 0;i<n;i++){
            System.out.println(sv[i]);
        }
    }
}

class SinhVien {
    private String ten;
    private String lop;
    private Date ngaysinh;
    private double gpa;
    private String maSV;
    private static int stt = 1;
    public SinhVien(String ten, String lop, Date ngaysinh, double gpa) {
        this.maSV = String.format("B20DCCN%03d", stt++);
        this.ten = ten;
        this.lop = lop;
        this.ngaysinh = ngaysinh;
        this.gpa = gpa;
    }
    public String name(){
        ten = ten.toLowerCase(); //b1
        String[] line = ten.split("\\s+"); //b2
        StringBuilder res = new StringBuilder();
        for(String word : line){
            StringBuilder sb = new StringBuilder(word);
            sb.setCharAt(0, Character.toUpperCase(sb.charAt(0)));
            res.append(sb).append(" ");
        }
        return res.toString().trim();
    }

    @Override 
    public String toString(){
        SimpleDateFormat dt = new SimpleDateFormat("dd/MM/yyyy");
        return String.format("%s %s %s %s %.2f", maSV, name(), lop, dt.format(ngaysinh), gpa);
    }
}